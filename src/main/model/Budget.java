package model;

import java.util.ArrayList;
import java.util.List;

public class Budget {
    private double monthlyBudget;
    private ArrayList<Expense> expenseList;
    private double totalAmountSpend;
    private double amountRemaining;

    /*
     * REQUIRES: monthlyBudget > 0;
     * EFFECTS: Initializes a new budget with the given budget amount,
     * an empty expenseList, 0 totalAmountSpend and amountRemaining as
     * the amount of the budget;
     */
    public Budget(double monthlyBudget) {
        

    }

    /*
     * REQUIRES: amount >= 0; name has a non-zero length; category is not null
     * MODIFIES: this
     * EFFECTS: add a new expense with the given amount, name and category
     * to the expenseList with a specific ID
     * add the given amount to the total amount
     * update amountRemaining
     * 
     * 
     */
    public void addNewExpense(String name, Double amount, ExpenseCategory category) {
        // Expense expense = new Expense(amount, name, category);

    }

    /*
     * REQUIRES: 0 <= index < total number of expenses
     * MODIFIES: this
     * EFFECTS: Removes the expense at the given index from the expenseList.
     * Updates total amount and amount remaining.
     */
    public void removeExpense(int index) {
    }

    /*
     * REQUIRES: 0 <= index < total number of expenses; name has a non-zero length
     * MODIFIES: this
     * EFFECTS: Modifies the name of the expense at the given index.
     */
    public void modifyExpenseName(int index, String name) {
    }

    /*
     * REQUIRES: 0 <= index < total number of expenses; amount >= 0
     * MODIFIES: this
     * EFFECTS: Modifies the amount of the expense at the given index.
     * Updates total amount spent and remaining budget.
     */
    public void modifyExpenseAmount(int index, double amount) {
    }

    /*
     * REQUIRES: budget > 0
     * MODIFIES: this
     * EFFECTS: Sets a new monthly budget.
     * Updates amount remaining based on the total amount spent.
     */
    public void setBudget(double budget) {
    }

    public double getBudgetAmount(){
        return 0;
    }

    public double getTotalAmountSpend() {
        return 0;
    }

    public List<Expense> getExpenseList() {
        return null;
    }

    public double getAmountRemaining(){
        return 0;
    }

    /*
     * REQUIRES: category is not null
     * EFFECTS: Returns a list of expenses in the given category.
     */
    public List<Expense> getListWithCategory(ExpenseCategory category) {
        return null;
    }

    /*
     * REQUIRES: category is not null
     * EFFECTS: Returns the total amount spent in the given category.
     */
    public double getExpenseAmountWithCategory(ExpenseCategory category) {
        return 0;
    }

}