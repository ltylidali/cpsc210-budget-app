package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import model.Budget;
import model.Expense;
import model.ExpenseCategory;
import persistence.JsonReader;
import persistence.JsonWriter;

/*
 * BudgetManager represents the user interface for the Budget Manager application.
 * It allows users to load a previous budget, set a new budget, and navigate through different menu options.
 */
public class BudgetManager {
    private static final String JSON_STORE = "./data/budget.json";
    private Budget budget;
    private Scanner input;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    // EFFECTS: runs the budget manager app
    public BudgetManager() {
        input = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        recoverData();
        displayMenu();
        handleDisplayMenu();

    }

    // MODIFIES: this
    // EFFECTS: asks user whether to recover the last saved budget or start fresh
    public void recoverData() {
        System.out.println("Would you like to recover the data from last time? (y/n)");
        String choice = getYesOrNoInput();

        if (choice.equals("y")) {
            attemptBudgetRecovery();
        } else {
            System.out.println("Starting a new monthly budget.");
            setBudget();
        }
    }

    /**
     * EFFECTS: Prompts the user until they enter 'y' or 'n', then returns the
     * input.
     */
    private String getYesOrNoInput() {
        while (true) {
            String choice = input.next().toLowerCase();
            if (choice.equals("y") || choice.equals("n")) {
                return choice;
            }
            System.out.println("Invalid input. Please enter 'y' or 'n'.");
        }
    }

    /**
     * MODIFIES: this
     * EFFECTS: Tries to load the budget from the previous session.
     * If unsuccessful, prompts the user to start a new budget.
     */
    private void attemptBudgetRecovery() {
        try {
            loadBudget();
            System.out.println("Your budget remains is $" + budget.getAmountRemaining());
            System.out.println("Press 'q' to return to the menu.");
            waitForReturnToMenu();
        } catch (IOException e) {
            System.out.println("No previous budget data found. Starting a new budget.");
            setBudget();
        }
    }

    /**
     * EFFECTS: Waits for the user to press 'q' before returning to the menu.
     */
    private void waitForReturnToMenu() {
        while (true) {
            String returnChoice = input.next();
            if (returnChoice.equals("q")) {
                return;
            }
            System.out.println("Invalid input. Please press 'q' to return.");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads budget from file and displays the remaining budget
    public void loadBudget() throws IOException {
        budget = jsonReader.read();
        if (budget == null) {
            throw new IOException();
        }
        System.out.println("Successfully loaded your budget.");
    }

    // MODIFIES: this
    // EFFECTS: prompts the user to set a budget
    public void setBudget() {
        System.out.println("Set your budget for this month:");
        double amount = input.nextDouble();
        budget = new Budget(amount);
        System.out.println("Budget set to: $" + budget.getBudgetAmount());
    }

    // EFFECTS: displays the menu options
    public void displayMenu() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("a - Add a new expense");
        System.out.println("c - Change your budget");
        System.out.println("d - Display expense records");
        System.out.println("r - View remaining budget");
        System.out.println("s - Save budget");
        System.out.println("q - Quit");
    }

    // EFFECTS: processes user input for the display menu
    public void handleDisplayMenu() {
        while (true) {
            System.out.println("\nEnter your choice: ");
            String command = input.next();
            if (command.equals("a")) {
                addNewExpense();
            } else if (command.equals("c")) {
                changeBudget();
            } else if (command.equals("d")) {
                displayExpenseRecord();
            } else if (command.equals("r")) {
                viewRemainBudget();
            } else if (command.equals("s")) {
                saveBudget();
                displayMenu();
            } else if (command.equals("q")) {
                promptSaveBeforeExit();
                break;
            } else {
                System.out.println("Invalid choice, please try again.");
            }
        }

    }

    // MODIFIES: this
    // EFFECTS: prompts user to enter a new expense and returns to the menu after
    // adding
    public void addNewExpense() {
        // name
        System.out.println("\nWhat is this expense?");
        System.out.println(">");
        String name = input.next();

        // amount
        System.out.println("How much does it cost?");
        System.out.println(">");
        double amount = input.nextDouble();
        // category
        ExpenseCategory category = selectCategory();

        // Add the expense
        budget.addNewExpense(name, amount, category);

        // output
        System.out.println("\nYour new expense created! It is:");
        System.out.println(name + ", $" + amount + ", " + category);
        System.out.println("Your remaining budget is $" + budget.getAmountRemaining());

        // Ask user to add new expense or return to menu
        System.out.println("\nPress 'a' to add more expenses.");
        System.out.println("Press 'q' to return to the menu.");
        String choice = input.next();

        if (choice.equals("q")) {
            displayMenu();
            handleDisplayMenu();
        } else if (choice.equals("a")) {
            addNewExpense();
        }
    }

    // EFFECTS: Displays category selection menu
    private void showCategoryMenu() {
        System.out.println("Which category is it?");
        System.out.println("a: FOOD");
        System.out.println("b: CLOTHING");
        System.out.println("c: EDUCATION");
        System.out.println("d: HOUSING");
        System.out.println("e: ENTERTAINMENT");
        System.out.println("f: OTHER");
    }

    // EFFECTS: select a category
    public ExpenseCategory selectCategory() {
        showCategoryMenu();
        String choice = input.next();
        switch (choice) {
            case "a":
                return ExpenseCategory.FOOD;
            case "b":
                return ExpenseCategory.CLOTHING;
            case "c":
                return ExpenseCategory.EDUCATION;
            case "d":
                return ExpenseCategory.HOUSING;
            case "e":
                return ExpenseCategory.ENTERTAINMENT;
            case "f":
                return ExpenseCategory.OTHER;
            default:
                System.out.println("Invalid choice, defaulting to OTHER.");
                return ExpenseCategory.OTHER;
        }
    }

    // MODIFIES: this
    // EFFECTS: prompts user to set a new budget and returns to the menu after
    // adding
    public void changeBudget() {
        input.next();
        System.out.println("Enter your new budget:");

        double newBudget = input.nextDouble();

        // set budget to the new budget
        budget.setBudget(newBudget);

        // Confirm the new budget
        System.out.println("\nYour new budget has been set! It is: $" + budget.getBudgetAmount());
        System.out.println("Your remaining budget is: $" + budget.getAmountRemaining());

        // Ask user to return to menu
        System.out.println("\nPress 'q' to return to the menu.");
        String choice = input.next();
        if (choice.equals("q")) {
            displayMenu();
            handleDisplayMenu();
        }

    }

    // EFFECTS: Displays expense record menu and handles user input
    public void displayExpenseRecord() {
        while (true) {

            System.out.println("\nSelect an option:");
            System.out.println("a - Display all expense history");
            System.out.println("c - Display expenses by category");
            System.out.println("p - Display category proportion");
            System.out.println("q - Return to the main menu");

            String choice = input.next();
            if (choice.equals("a")) {
                displayAllRecord();
            } else if (choice.equals("c")) {
                displayByCategory();
            } else if (choice.equals("p")) {
                displayByProportion();
            } else if (choice.equals("q")) {
                displayMenu();
                return;
            } else {
                System.out.println("Invalid choice, please try again.");
            }
        }

    }

    // EFFECTS: Displays all recorded expenses
    public void displayAllRecord() {
        if (budget.getExpenseList().size() == 0) {
            System.out.println("\nNo expenses recorded yet.");
        } else {
            System.out.println("\nExpense History:");
            int index = 0;
            for (Expense expense : budget.getExpenseList()) {
                index++;
                System.out.println(index + ". " + expense.getExpenseName()
                        + ", $" + expense.getExpenseAmount()
                        + ", Category: " + expense.getExpenseCategory());
            }

            // Goes back to the expense record menu
            System.out.println("\nPress 'd' to delete a record.");
            System.out.println("Press 'q' to return to the previous menu.");
            String choice = input.next();
            if (choice.equalsIgnoreCase("q")) {
                return;
            } else if (choice.equalsIgnoreCase("d")) {
                deleteRecord();
            }

        }

    }

    // EFFECTS: delete record by index
    public void deleteRecord() {
        System.out.println("Please enter the index of the record you want to delete");
        int index = input.nextInt();
        List<Expense> expenses = budget.getExpenseList();
        Expense expense = expenses.get(index - 1);
        expenses.remove(index - 1);
        System.out.println("\n" + expense.getExpenseName() + " has been removed!");
        System.out.println("\nPress 'q' to return to the main menu.");
        String choice = input.next();
        if (choice.equalsIgnoreCase("q")) {
            displayMenu();
            handleDisplayMenu();
        }

    }

    // EFFECTS: Displays all recorded expenses

    public void displayByCategory() {

        ExpenseCategory category = selectCategory();

        List<Expense> categoryExpenses = budget.getListWithCategory(category);

        System.out.println("\nExpenses in category: " + category);
        if (categoryExpenses.isEmpty()) {
            System.out.println("No expenses recorded in this category.");
        } else {
            int index = 0;
            for (Expense expense : categoryExpenses) {
                index++;
                System.out.println(index + ". " + expense.getExpenseName()
                        + ", $" + expense.getExpenseAmount());
            }
        }

        // Goes back to the expense record menu
        System.out.println("\nPress 'q' to return to the previous menu.");
        String choice = input.next();
        if (choice.equalsIgnoreCase("q")) {
            displayExpenseRecord();
        }
    }

    // EFFECTS: Displays the proportion of spending by category
    public void displayByProportion() {
        System.out.println("\nSpending breakdown by category:");

        double totalAmountSpend = budget.getTotalAmountSpend();

        if (totalAmountSpend == 0) {
            System.out.println("No expenses recorded yet.");
        } else {
            for (ExpenseCategory category : ExpenseCategory.values()) {
                double categoryAmount = budget.getExpenseAmountWithCategory(category);
                if (categoryAmount > 0) {
                    double percentage = categoryAmount / totalAmountSpend * 100;
                    System.out.printf("- %s $%.2f : %.2f%% of total spending%n",
                            category, categoryAmount, percentage);

                }
            }
        }

        // Goes back to the expense record menu
        System.out.println("\nPress 'q' to return to the previous menu.");
        String choice = input.next();
        if (choice.equalsIgnoreCase("q")) {
            displayExpenseRecord();
        }
    }

    // EFFECTS: Displays the remaining budget and allows returning to the menu
    public void viewRemainBudget() {
        System.out.println("\nYour remaining budget is: $" + budget.getAmountRemaining());

        // Ask user to return to menu
        System.out.println("\nPress 'q' to return to the menu.");
        String choice = input.next();
        if (choice.equals("q")) {
            displayMenu();
            handleDisplayMenu();
        }
    }

    // EFFECTS: Saves the current budget to a file
    private void saveBudget() {
        try {
            jsonWriter.open();
            jsonWriter.write(budget);
            jsonWriter.close();
            System.out.println("Your budget has been saved successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("Error: Unable to save budget.");
        }

    }

    // EFFECTS: prompts the user to save before exiting
    private void promptSaveBeforeExit() {
        System.out.println("Would you like to save your budget before exiting? (y/n)");
        String choice = input.next().toLowerCase();
        if (choice.equals("y")) {
            saveBudget();

        }
        System.out.println("Goodbye!");
        System.exit(0);
    }

}