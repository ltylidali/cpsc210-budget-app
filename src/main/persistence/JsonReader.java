package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Budget;
import model.ExpenseCategory;
import model.Expense;

/*Represents a reader that reads workroom from JSON data stored in file
 * Modeled after JsonReader in the CPSC 210 JsonSerializationDemo
*/

public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads budget from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Budget read() throws IOException{
        String jsonData = readFile(source);
        if (jsonData.trim().isEmpty()) {
            throw new IOException();
        }
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseBudget(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try(Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses budget from JSON object and returns it
    private Budget parseBudget(JSONObject jsonObject) {
        Double monthlyBudget = jsonObject.getDouble("budget");
        Budget budget = new Budget(monthlyBudget);
        addExpenseList(budget, jsonObject);
        
        return budget;
    }

    // MODIFIES: budget
    // EFFECTS: parses expenses from JSON object and adds them to budget
    private void addExpenseList(Budget budget, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("expenses");
        for(Object json:jsonArray){
            JSONObject nextExpense = (JSONObject) json;
            addExpense(budget, nextExpense);
        }
    }

    // MODIFIES: budget
    // EFFECTS: parses thingy from JSON object and adds it to budget
    private void addExpense(Budget budget, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Double expenseAmount = jsonObject.getDouble("amount");
        ExpenseCategory category = ExpenseCategory.valueOf(jsonObject.getString("category"));
        
        budget.addNewExpense(name, expenseAmount, category);
    }

}
