package persistence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Budget;
import model.Expense;
import model.ExpenseCategory;

/**
 * Modeled after JsonReaderTest in the CPSC 210 JsonSerializationDemo
 */

public class JsonReaderTest extends JsonTest {
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Budget bd = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyFile(){
        JsonReader reader = new JsonReader("./data/testReaderEmptyFile.json");
        try {
            Budget budget = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            
        }
    }

    @Test
    void testReaderEmptyBudget(){
        JsonReader reader = new JsonReader("./data/testReaderEmptyBudget.json");
        try {
            Budget budget = reader.read();
            assertEquals(2000, budget.getBudgetAmount(),0.01);
            assertTrue(budget.getExpenseList().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralBudget(){
        JsonReader reader = new JsonReader("./data/testReaderGeneralBudget.json");
        try {
            Budget budget = reader.read();
            assertEquals(2000, budget.getBudgetAmount(),0.01);
            List<Expense> expenseList = budget.getExpenseList();
            assertEquals(2, expenseList.size());
            checkExpense("Apple", 5.0, ExpenseCategory.FOOD, expenseList.get(0));
            checkExpense("Suit", 150.0, ExpenseCategory.CLOTHING, expenseList.get(1));
        } catch (Exception e) {
            fail("Couldn't read from file");
        }
    }
}
