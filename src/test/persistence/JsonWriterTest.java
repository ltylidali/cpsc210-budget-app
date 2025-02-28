package persistence;

import org.junit.jupiter.api.Test;

import model.Budget;

import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

/**
 * Modeled after JsonWriterTest in the CPSC 210 JsonSerializationDemo
 */
public class JsonWriterTest extends JsonTest{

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
    void testWriterEmptyBudgetList(){
        try {
            Budget bd = new Budget(2000);
            JsonWriter budgWriter = new JsonWriter("./data/testWriterEmptyBudget.json");
            budgWriter.open();
            budgWriter.write(bd);
            budgWriter.close();

            
            

        } catch (Exception e) {
            // TODO: handle exception
        }
    }


}
