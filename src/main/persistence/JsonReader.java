package persistence;

import java.io.IOException;

import org.json.JSONObject;

import model.Budget;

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
        // TODO
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) {
        // TODO

        return null;
    }

    // EFFECTS: parses budget from JSON object and returns it
    private Budget parseBudget(JSONObject jsonObject) {
        // TODO
        return null;
    }

    // MODIFIES: budget
    // EFFECTS: parses expenses from JSON object and adds them to budget
    private void addExpenseList(Budget budget, JSONObject jsonObject) {
        // TODO
    }

    // MODIFIES: budget
    // EFFECTS: parses thingy from JSON object and adds it to budget
    private void addExpense(Budget budget, JSONObject jsonObject) {
        // TODO
    }

}
