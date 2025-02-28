package persistence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.Budget;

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
}
