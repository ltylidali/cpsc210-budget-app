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

    @Test
    void testRemoveExpenses(){
        testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
       testBudget.addNewExpense("Latte", 6.5, ExpenseCategory.FOOD);
        testBudget.removeExpense(0);
        assertEquals(1, testBudget.getExpenseList().size());
        Expense expense2 = testBudget.getExpenseList().get(0);
        assertEquals("Latte", expense2.getExpenseName());
        assertEquals(6.5, testBudget.getTotalAmountSpend(),0.001);
        assertEquals(1993.5, testBudget.getAmountRemaining(),0.001);
        
    }

    @Test
    void testModifyExpenseName(){
        testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
        testBudget.addNewExpense("Latte", 6.5, ExpenseCategory.FOOD);
        assertEquals("Jeans", testBudget.getExpenseList().get(0).getExpenseName());
        testBudget.modifyExpenseName(0, "Shirt");
        assertEquals("Shirt", testBudget.getExpenseList().get(0).getExpenseName());
    }

    @Test
    void testModifyExpenseAmount(){
        testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
        testBudget.addNewExpense("Latte", 6.5, ExpenseCategory.FOOD);
        
        assertEquals(200.0, testBudget.getExpenseList().get(0).getExpenseAmount());
        assertEquals(6.5, testBudget.getExpenseList().get(1).getExpenseAmount());
    
        testBudget.modifyExpenseAmount(0, 120.0);
        assertEquals(120.0, testBudget.getExpenseList().get(0).getExpenseAmount());
    
        testBudget.modifyExpenseAmount(1, 10.0);
        assertEquals(10.0, testBudget.getExpenseList().get(1).getExpenseAmount());
    
        assertEquals(130.0, testBudget.getTotalAmountSpend(), 0.001); 
        assertEquals(1870.0, testBudget.getAmountRemaining(), 0.001);
    }

    @Test
    void testSetBudget(){
        testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
        testBudget.addNewExpense("Latte", 10.0, ExpenseCategory.FOOD);
        assertEquals(1790.0, testBudget.getAmountRemaining(), 0.001);

        testBudget.setBudget(3000);
        assertEquals(2790.0, testBudget.getAmountRemaining(), 0.001);
    }
    
    @Test
    void testGetListWithCategory(){
        testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
        testBudget.addNewExpense("Latte", 10.0, ExpenseCategory.FOOD);
        testBudget.addNewExpense("Shirt", 120.0, ExpenseCategory.CLOTHING);
        assertEquals(2, testBudget.getListWithCategory(ExpenseCategory.CLOTHING).size());
        assertEquals(1, testBudget.getListWithCategory(ExpenseCategory.FOOD).size());
        assertEquals(0, testBudget.getListWithCategory(ExpenseCategory.HOUSING).size());
    }
    


    @Test
    void testGetExpenseAmountWithCategory(){
        testBudget.addNewExpense("Jeans", 200.0, ExpenseCategory.CLOTHING);
        testBudget.addNewExpense("Latte", 10.0, ExpenseCategory.FOOD);
        testBudget.addNewExpense("Shirt", 120.0, ExpenseCategory.CLOTHING);
        assertEquals(320.0, testBudget.getExpenseAmountWithCategory(ExpenseCategory.CLOTHING));
        assertEquals(10.0, testBudget.getExpenseAmountWithCategory(ExpenseCategory.FOOD));
        assertEquals(0.0, testBudget.getExpenseAmountWithCategory(ExpenseCategory.HOUSING));

    }



}
