package persistence;

import org.junit.jupiter.api.Test;

import model.Budget;
import model.Expense;
import model.ExpenseCategory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

/**
 * Modeled after JsonWriterTest in the CPSC 210 JsonSerializationDemo
 */
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            Budget budget = new Budget(2000);
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyBudget() {
        try {
            Budget bd = new Budget(2000);
            JsonWriter budgWriter = new JsonWriter("./data/testWriterEmptyBudget.json");
            budgWriter.open();
            budgWriter.write(bd);
            budgWriter.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyBudget.json");
            bd = reader.read();
            assertEquals(2000, bd.getBudgetAmount(), 0.01);
            assertTrue(bd.getExpenseList().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralBudget() {
        try {

            Budget budget = new Budget(2000);
            budget.addNewExpense("Apple", 5.0, ExpenseCategory.FOOD);
            budget.addNewExpense("Suit", 150.0, ExpenseCategory.CLOTHING);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralBudget.json");
            writer.open();
            writer.write(budget);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralBudget.json");
            budget = reader.read();
            assertEquals(2000, budget.getBudgetAmount(), 0.01);
            List<Expense> expenseList = budget.getExpenseList();
            assertEquals(2, expenseList.size());
            checkExpense("Apple", 5.0, ExpenseCategory.FOOD, expenseList.get(0));
            checkExpense("Suit", 150.0, ExpenseCategory.CLOTHING, expenseList.get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
