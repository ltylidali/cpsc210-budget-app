package model;

import model.ExpenseCategory;
import model.Expense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestExpense {
    private Expense testExpense;

    @BeforeEach
    void runBefore() {
        testExpense = new Expense(100, "shirt", ExpenseCategory.CLOTHING);
    }

    @Test
    void testConstructor() {
        assertEquals(100, testExpense.getExpenseAmount());
        assertEquals("shirt", testExpense.getExpenseName());
        assertEquals(ExpenseCategory.CLOTHING, testExpense.getExpenseCategory());

    }

    @Test
    void testSetExpenseAmount() {
        testExpense.setExpenseAmount(200);
        assertEquals(200, testExpense.getExpenseAmount());
    }

    @Test
    void testSetExpenseName() {
        testExpense.setExpenseName("jeans");
        assertEquals("jeans", testExpense.getExpenseName());
    }

    @Test
    void testSetCategory() {
        testExpense.setCategory(ExpenseCategory.EDUCATION);
        assertEquals(ExpenseCategory.EDUCATION, testExpense.getExpenseCategory());
    }

   
}
