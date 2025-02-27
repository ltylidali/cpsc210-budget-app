package model;

import org.json.JSONObject;

import persistence.Writable;

public class Expense implements Writable {
    private double expenseAmount;
    private String expenseName;
    private ExpenseCategory expenseCategory;

    /*
     * REQUIRES: expenseAmount >= 0; expenseName has a non-zero length;
     * EFFECTS: Initializes an expense with the given amount, name, and category.
     */
    public Expense(double amount, String name, ExpenseCategory category) {
        this.expenseAmount = amount;
        this.expenseName = name;
        this.expenseCategory = category;

    }

    /*
     * REQUIRES: expense >= 0
     * MODIFIES: this
     * EFFECTS: change the expenseAmount to the new input amount
     */
    public void setExpenseAmount(double amount) {
        this.expenseAmount = amount;

    }

    /*
     * REQUIRES: name has a non-zero length
     * MODIFIES: this
     * EFFECTS: change the expenseName to the new input name
     */
    public void setExpenseName(String name) {
        this.expenseName = name;
    }

    /*
     * REQUIRES: category is not null
     * MODIFIES: this
     * EFFECTS: change the category to the new input category
     */
    public void setCategory(ExpenseCategory category) {
        this.expenseCategory = category;
    }

    public double getExpenseAmount() {
        return this.expenseAmount;
    }

    public String getExpenseName() {
        return this.expenseName;
    }

    public ExpenseCategory getExpenseCategory() {
        return this.expenseCategory;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", expenseName);
        json.put("amount", expenseAmount);
        json.put("category", expenseCategory.toString());
        return json;
    }

}
