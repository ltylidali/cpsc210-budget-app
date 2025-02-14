package model;

import model.ExpenseCategory;
import model.Expense;
import model.Budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class testBudget {

    private Budget testBudget;

    @BeforeEach
    void runBefore() {
        testBudget = new Budget(2000);
    }

    @Test
    void testConstructor(){
        assertEquals(2000, testBudget.getBudgetAmount());
        assertEquals(0, testBudget.getExpenseList().size());
        assertEquals(0, testBudget.getTotalAmountSpend());
        assertEquals(2000, testBudget.getAmountRemaining());
    }

    @Test
    void testAddNewExpense(){
       testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
       assertEquals(1, testBudget.getExpenseList().size());
       Expense expense1 = testBudget.getExpenseList().get(0);
       assertEquals("Jeans", expense1.getExpenseName());
       assertEquals(200.0, expense1.getExpenseAmount());
       assertEquals(ExpenseCategory.CLOTHING, expense1.getExpenseCategory());
       assertEquals(200, testBudget.getTotalAmountSpend());
       assertEquals(1800, testBudget.getAmountRemaining());
       assertEquals(2000, testBudget.getBudgetAmount());
       
    }

    @Test
    void testAddMultiNewExpense(){
       testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
       testBudget.addNewExpense("Latte", 6.5, ExpenseCategory.FOOD);
       assertEquals(2, testBudget.getExpenseList().size());
       Expense expense2 = testBudget.getExpenseList().get(1);
       assertEquals("Latte", expense2.getExpenseName());
       assertEquals(6.5, expense2.getExpenseAmount());
       assertEquals(ExpenseCategory.FOOD, expense2.getExpenseCategory());
       assertEquals(206.5, testBudget.getTotalAmountSpend());
       assertEquals(1793.5, testBudget.getAmountRemaining());
       assertEquals(2000, testBudget.getBudgetAmount());
       

    }

}
