package model;

import model.Event;
import model.EventLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class Budget implements Writable {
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
        this.monthlyBudget = monthlyBudget;
        expenseList = new ArrayList<>();
        totalAmountSpend = 0;
        amountRemaining = monthlyBudget;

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
        Expense expense = new Expense(amount, name, category);
        totalAmountSpend += amount;
        amountRemaining = monthlyBudget - totalAmountSpend;
        expenseList.add(expense);

        // add eventlog records
        EventLog.getInstance().logEvent(new Event("Expense added: "
                + name + ", $" + amount + ", " + category));
    }

    /*
     * REQUIRES: 0 <= index < total number of expenses
     * MODIFIES: this
     * EFFECTS: Removes the expense at the given index from the expenseList.
     * Updates total amount and amount remaining.
     */
    public void removeExpense(int index) {
        Expense removed = expenseList.get(index);
        double amount = expenseList.get(index).getExpenseAmount();
        expenseList.remove(index);
        totalAmountSpend -= amount;
        amountRemaining = monthlyBudget - totalAmountSpend;
        // add eventlog records
        EventLog.getInstance().logEvent(new Event("Expense removed: "
                + removed.getExpenseName() + ", $" + amount + ", " + removed.getExpenseCategory()));
    }

    /*
     * REQUIRES: 0 <= index < total number of expenses; name has a non-zero length
     * MODIFIES: this
     * EFFECTS: Modifies the name of the expense at the given index.
     */
    public void modifyExpenseName(int index, String name) {
        Expense expense = expenseList.get(index);
        expense.setExpenseName(name);
    }

    /*
     * REQUIRES: 0 <= index < total number of expenses; amount >= 0
     * MODIFIES: this
     * EFFECTS: Modifies the amount of the expense at the given index.
     * Updates total amount spent and remaining budget.
     */
    public void modifyExpenseAmount(int index, double amount) {
        Expense expense = expenseList.get(index);
        double previousAmount = expense.getExpenseAmount();
        expense.setExpenseAmount(amount);
        totalAmountSpend = totalAmountSpend - previousAmount + amount;
        amountRemaining = monthlyBudget - totalAmountSpend;
    }

    /*
     * REQUIRES: budget > 0
     * MODIFIES: this
     * EFFECTS: Sets a new monthly budget.
     * Updates amount remaining based on the total amount spent.
     */
    public void setBudget(double budget) {
        this.monthlyBudget = budget;
        amountRemaining = monthlyBudget - totalAmountSpend;
        // add eventlog records
        EventLog.getInstance().logEvent(new Event("Monthly budget set to: $" + budget));
    }

    public double getBudgetAmount() {
        return monthlyBudget;
    }

    public double getTotalAmountSpend() {
        return totalAmountSpend;
    }

    public List<Expense> getExpenseList() {
        return Collections.unmodifiableList(expenseList);
    }

    public double getAmountRemaining() {
        return amountRemaining;
    }

    /*
     * REQUIRES: category is not null
     * EFFECTS: Returns a list of expenses in the given category.
     */
    public List<Expense> getListWithCategory(ExpenseCategory category) {
        List<Expense> categoryList = new ArrayList<>();
        for (Expense expense : expenseList) {
            if (expense.getExpenseCategory().equals(category)) {
                categoryList.add(expense);
            }
        }
        return categoryList;
    }

    /*
     * REQUIRES: category is not null
     * EFFECTS: Returns the total amount spent in the given category.
     */
    public double getExpenseAmountWithCategory(ExpenseCategory category) {
        double categoryAmount = 0;
        for (Expense expense : expenseList) {
            if (expense.getExpenseCategory().equals(category)) {
                categoryAmount += expense.getExpenseAmount();
            }
        }
        return categoryAmount;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("budget", monthlyBudget);
        json.put("expenses", expenseListTJsonArray());
        return json;
    }

    // EFFECTS: returns things in this budget as a JSON array
    private JSONArray expenseListTJsonArray() {
        JSONArray jsonArray = new JSONArray();

        for (Expense e : expenseList) {
            jsonArray.put(e.toJson());
        }

        return jsonArray;
    }

}