package ui;

import static org.junit.jupiter.api.Assumptions.abort;

import java.util.Scanner;

import model.Budget;
import model.ExpenseCategory;

public class BudgetManager {
    private Budget budget;
    private Scanner input;

    // EFFECTS: runs the budget manager app
    public BudgetManager() {
        input = new Scanner(System.in);
        setBudget();
        displayMenu();
        handleDisplayMenu();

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
    }

    // EFFECTS: processes user input for the display menu
    public void handleDisplayMenu() {
        System.out.println("\nEnter your choice: ");
        String command = input.next();
        if (command.equals("a")) {
            addNewExpense();
        } else if (command.equals("c")){
            changeBudget();
        }
    }

    public void addNewExpense() {
        input.nextLine();
        // name
        System.out.println("\nWhat is this expense?");
        System.out.println(">");
        String name = input.nextLine();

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

        // Ask user to return to menu
        System.out.println("\nPress 'q' to return to the menu.");
        String choice = input.next();
        if (choice.equals("q")) {
            displayMenu();
            handleDisplayMenu();
        }
    }

    // EFFECTS: select a category
    public ExpenseCategory selectCategory() {
        System.out.println("Which category is it?");
        System.out.println("a: FOOD");
        System.out.println("b: CLOTHING");
        System.out.println("c: EDUCATION");
        System.out.println("d: HOUSING");
        System.out.println("e: ENTERTAINMENT");
        System.out.println("f: OTHER");
        System.out.print("> ");

        String choice = input.next().toLowerCase();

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
    
    //EFFECTS: change budget
    public void changeBudget(){
        input.nextLine();
        System.out.println("Input your new budget:");
        double newBudget = input.nextDouble();

        //set budget to the new budget
        budget.setBudget(newBudget);

        //Confirm user with the new budget
        System.out.println("Your new budget created! It is: $" + budget.getBudgetAmount() );
        System.out.println("Your remaining budget is: $" +budget.getAmountRemaining());
        
        // Ask user to return to menu
        System.out.println("\nPress 'q' to return to the menu.");
        String choice = input.next();
        if (choice.equals("q")) {
            displayMenu();
            handleDisplayMenu();
        }

    }
}