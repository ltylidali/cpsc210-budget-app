package ui;

import java.io.IOException;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import model.Budget;
import model.ExpenseCategory;
import persistence.JsonReader;

/*
 * BudgetManagerGUI represents the graphical user interface for the Budget Manager application.
 * It allows users to load a previous budget, set a new budget, and navigate through different menu options.
 */

public class BudgetManagerGUI extends JFrame {
    public static final int WIDTH = 600;
    public static final int HEIGHT = 400;
    private JLabel budgetStatusLabel;
    private Budget budget;
    private JsonReader jsonReader;
    private JPanel menuPanel;
    private JComboBox<String> menuDropdown;

    /**
     * EFFECTS: Initializes the GUI, sets up layout and UI components.
     * MODIFIES: this
     */
    public BudgetManagerGUI() {
        super("Budget Manager");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        jsonReader = new JsonReader("./data/budget.json");
        loadMainPanel();

        setVisible(true);
    }

    /**
     * MODIFIES: this
     * EFFECTS: Loads the main UI panel, including welcome message, recovery prompt,
     * and menu panel.
     */
    private void loadMainPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel welcomeLabel = new JLabel("Welcome to Budget Manager");
        welcomeLabel.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(welcomeLabel);

        panel.add(Box.createVerticalStrut(10));
        panel.add(createQuestionPanel());

        panel.add(Box.createVerticalStrut(20));

        budgetStatusLabel = new JLabel("");
        budgetStatusLabel.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(budgetStatusLabel);

        menuPanel = createMenuPanel();
        menuPanel.setVisible(false);
        panel.add(menuPanel);

        add(panel);
    }

    /**
     * * MODIFIES: this
     * EFFECTS: Creates a panel with a question asking if the user wants to recover
     * previous budget data.
     */
    private JPanel createQuestionPanel() {
        JPanel questionPanel = new JPanel();
        JLabel questionLabel = new JLabel("Would you like to recover your previous budget?");
        JButton yesButton = new JButton("Yes");
        JButton noButton = new JButton("No");

        yesButton.addActionListener(e -> handleYesClick());
        noButton.addActionListener(e -> promptNewBudget());

        questionPanel.add(questionLabel);
        questionPanel.add(yesButton);
        questionPanel.add(noButton);

        return questionPanel;
    }

    /**
     * MODIFIES: this
     * EFFECTS: Handles the event when the user clicks "Yes" to recover the previous
     * budget.
     */
    private void handleYesClick() {
        try {
            budget = jsonReader.read();
            if (budget != null) {
                budgetStatusLabel.setText("Your budget has been recovered: $" + budget.getAmountRemaining());
            } else {
                budgetStatusLabel.setText("No previous budget data found.");
            }
            menuPanel.setVisible(true);
        } catch (IOException e) {
            budgetStatusLabel.setText("Error: Unable to recover budget.");
        }
    }

    /**
     * MODIFIES: budget
     * EFFECTS: Prompts user to enter a new budget, updates budget label and shows
     * menu.
     */
    private void promptNewBudget() {
        String input = JOptionPane.showInputDialog(this, "Enter your new budget:", "New Budget",
                JOptionPane.PLAIN_MESSAGE);

        if (input != null) {
            try {
                double newBudgetAmount = Double.parseDouble(input);
                budget = new Budget(newBudgetAmount);
                budgetStatusLabel.setText("Your new budget is: $" + budget.getBudgetAmount());
                menuPanel.setVisible(true);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid number.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * MODIFIES: this
     * EFFECTS: Creates the main menu panel with a dropdown menu for user actions.
     */
    private JPanel createMenuPanel() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        JLabel menuLabel = new JLabel("What would you like to do?");
        menuLabel.setAlignmentX(CENTER_ALIGNMENT);
        menuPanel.add(menuLabel);

        menuPanel.add(Box.createVerticalStrut(10));

        String[] menuOptions = {
                "Select an option",
                "Add a new expense",
                "Change your budget",
                "Display expense records",
                "Save budget",
                "Quit"
        };

        menuDropdown = new JComboBox<>(menuOptions);
        menuDropdown.setAlignmentX(CENTER_ALIGNMENT);

        JButton okButton = new JButton("OK");
        okButton.setAlignmentX(CENTER_ALIGNMENT);

        okButton.addActionListener(e -> handleMenuSelection());

        JPanel selectionPanel = new JPanel();
        selectionPanel.add(menuDropdown);
        selectionPanel.add(okButton);

        menuPanel.add(selectionPanel);

        return menuPanel;

    }

    /**
     * EFFECTS: Handles the user's selection from the dropdown when "OK" is clicked.
     * Triggers the corresponding action based on user choice.
     */
    private void handleMenuSelection() {
        String selectedOption = (String) menuDropdown.getSelectedItem();

        switch (selectedOption) {
            case "Add a new expense":
                handleAddExpense(); // Reusing the budget prompt method
                break;
            case "Change your budget":
                promptNewBudget();
                break;
            default:
                JOptionPane.showMessageDialog(this, "You selected: " + selectedOption);
                break;
        }
    }

    /**
     * MODIFIES: budget
     * EFFECTS: Prompts the user for expense details and adds a new expense to the
     * budget.
     */
    private void handleAddExpense() {
        if (budget == null) {
            JOptionPane.showMessageDialog(this, "No budget set. Please set a budget first.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Prompt for expense name
        String expenseName = JOptionPane.showInputDialog(this, "Enter the expense name:", "New Expense",
                JOptionPane.PLAIN_MESSAGE);
        if (expenseName == null || expenseName.trim().isEmpty()) {
            return; // User canceled or entered an empty name
        }

        // Prompt for expense amount
        String expenseAmountStr = JOptionPane.showInputDialog(this, "Enter the expense amount:", "New Expense",
                JOptionPane.PLAIN_MESSAGE);
        if (expenseAmountStr == null) {
            return; // User canceled
        }

        double expenseAmount;
        try {
            expenseAmount = Double.parseDouble(expenseAmountStr);
            if (expenseAmount <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a valid positive amount.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter a number.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Prompt for category selection
        String[] categories = { "FOOD", "CLOTHING", "EDUCATION", "HOUSING", "ENTERTAINMENT", "OTHER" };
        String selectedCategory = (String) JOptionPane.showInputDialog(this, "Select a category:", "Expense Category",
                JOptionPane.QUESTION_MESSAGE, null, categories, categories[0]);

        if (selectedCategory == null) {
            return; // User canceled
        }

        // Add expense to budget
        budget.addNewExpense(expenseName, expenseAmount, ExpenseCategory.valueOf(selectedCategory));

        // Update budget status label
        budgetStatusLabel.setText("Expense added! Remaining budget: $" + budget.getAmountRemaining());
    }
}
