package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Expense;
import model.ExpenseCategory;

/**
 * Modeled after JsonTest in the CPSC 210 JsonSerializationDemo
 */
public class JsonTest {

    protected void checkExpense(String name, Double amount, ExpenseCategory category, Expense expense ){
        assertEquals(name, expense.getExpenseName());
        assertEquals(amount, expense.getExpenseAmount(), 0.01);
        assertEquals(category, expense.getExpenseCategory());
    }
}
