package model;

public class Expense {
    private int expenseAmount;
    private String expenseName;
    private ExpenseCategory expenseCategory;

    /*
     * REQUIRES: expenseAmount >= 0; expenseName has a non-zero length;
     * EFFECTS:  Initializes an expense with the given amount, name, and category.
     */
    public Expense(double amount, String name, ExpenseCategory category) {

    }

    /*
     * REQUIRES: expense >= 0
     * MODIFIES: this
     * EFFECTS: change the expenseAmount to the new input amount
     */
    public void setExpenseAmount(double amount) {

    }

    /*
     * REQUIRES: name has a non-zero length
     * MODIFIES: this
     * EFFECTS: change the expenseName to the new input name
     */
    public void setExpenseName(String name) {

    }

    /*
     * REQUIRES:  category is not null
     * MODIFIES: this
     * EFFECTS: change the category to the new input category
     */
    public void setCategory(ExpenseCategory category) {

    }

    public double getExpenseAmount() {
        return 0;
    }

    public String getExpenseName() {
        return null;
    }

    public ExpenseCategory getExpenseCategories() {
        return null;
    }

}
