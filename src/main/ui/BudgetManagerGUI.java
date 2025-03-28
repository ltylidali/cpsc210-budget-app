package ui;

import java.io.IOException;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import model.Budget;
import model.Event;
import model.EventLog;
import model.Expense;
import model.ExpenseCategory;
import persistence.JsonReader;
import java.io.FileNotFoundException;
import persistence.JsonWriter;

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

        // Add custom window closing behavior
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                promptSaveBeforeExit();
            }
        });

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
        ImageIcon originalIcon = new ImageIcon("./data/logo.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon logo = new ImageIcon(scaledImage);

        JLabel logoLabel = new JLabel(logo);
        logoLabel.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(logoLabel);
        panel.add(Box.createVerticalStrut(10));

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
                EventLog.getInstance().logEvent(new Event("New budget created: $" + newBudgetAmount));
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
                "Start a new budget",
                "Remove an expense",
                "Display expense records",
                "Save budget"
        };

        JPanel selectionPanel = createMenuSelectionPanel(menuOptions);
        menuPanel.add(selectionPanel);

        return menuPanel;
    }

    /**
     * EFFECTS: Creates and returns a panel that contains the menu dropdown and OK
     * button.
     */
    private JPanel createMenuSelectionPanel(String[] menuOptions) {
        menuDropdown = new JComboBox<>(menuOptions);
        menuDropdown.setAlignmentX(CENTER_ALIGNMENT);

        JButton okButton = new JButton("OK");
        okButton.setAlignmentX(CENTER_ALIGNMENT);
        okButton.addActionListener(e -> handleMenuSelection());

        JPanel selectionPanel = new JPanel();
        selectionPanel.add(menuDropdown);
        selectionPanel.add(okButton);

        return selectionPanel;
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
            case "Start a new budget":
                promptNewBudget();
                break;
            case "Display expense records":
                handleDisplayRecords();
                break;
            case "Save budget":
                saveBudget();
                break;
            case "Remove an expense":
                handleRemoveExpense();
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
        Double expenseAmount = promptForExpenseAmount();
        if (expenseAmount == null) {
            return; // User canceled or entered an invalid amount
        }

        // Prompt for category selection
        String selectedCategory = promptCategorySelection();
        if (selectedCategory == null) {
            return; // User canceled
        }

        // Add expense to budget
        budget.addNewExpense(expenseName, expenseAmount, ExpenseCategory.valueOf(selectedCategory));

        // Update budget status label
        budgetStatusLabel.setText("Expense added! Remaining budget: $" + budget.getAmountRemaining());
    }

    /**
     * EFFECTS: Prompts the user to enter an expense amount and returns it.
     * Returns null if the user cancels or enters an invalid amount.
     */
    private Double promptForExpenseAmount() {
        while (true) {
            String expenseAmountStr = JOptionPane.showInputDialog(this, "Enter the expense amount:", "New Expense",
                    JOptionPane.PLAIN_MESSAGE);
            if (expenseAmountStr == null) {
                return null; // User canceled
            }
            try {
                double expenseAmount = Double.parseDouble(expenseAmountStr);
                if (expenseAmount > 0) {
                    return expenseAmount;
                }
            } catch (NumberFormatException e) {
                // Do nothing, loop again to ask for valid input
            }
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter a positive number.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * EFFECTS: Prompts the user to select a category and returns the selection.
     * Returns null if the user cancels.
     */
    private String promptCategorySelection() {
        String[] categories = { "FOOD", "CLOTHING", "EDUCATION", "HOUSING", "ENTERTAINMENT", "OTHER" };
        return (String) JOptionPane.showInputDialog(this, "Select a category:", "Expense Category",
                JOptionPane.QUESTION_MESSAGE, getStandardIcon(), categories, categories[0]);
    }

    /**
     * EFFECTS: Prompts the user with options for viewing expense records.
     */
    private void handleDisplayRecords() {
        String[] options = { "Show all expenses", "Filter by category", "Show spending breakdown" };
        String selectedOption = (String) JOptionPane.showInputDialog(
                this, "Choose an option:", "Expense Records",
                JOptionPane.QUESTION_MESSAGE, getStandardIcon(), options, options[0]);

        if (selectedOption == null) {
            return; // User canceled
        }

        switch (selectedOption) {
            case "Show all expenses":
                displayAllExpenses();
                break;
            case "Filter by category":
                displayExpensesByCategory();
                break;
            case "Show spending breakdown":
                displaySpendingBreakdown();
                break;
        }
    }

    /**
     * EFFECTS: Displays a list of expenses in a table format.
     */
    private void displayExpensesTable(List<Expense> expenses, String title) {
        if (expenses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No expenses recorded yet.");
            return;
        }

        // Define column headers
        String[] columnNames = { "Index", "Name", "Amount ($)", "Category" };

        // Create table model
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        // Populate table with expenses
        int index = 1;
        for (Expense expense : expenses) {
            Object[] rowData = {
                    index++,
                    expense.getExpenseName(),
                    expense.getExpenseAmount(),
                    expense.getExpenseCategory()
            };
            tableModel.addRow(rowData);
        }

        // Create table and wrap it in a scrollable pane
        JTable expenseTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(expenseTable);

        // Show table in a dialog
        JOptionPane.showMessageDialog(this, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * EFFECTS: Displays all recorded expenses in a table format.
     */
    private void displayAllExpenses() {
        displayExpensesTable(budget.getExpenseList(), "Expense History");
    }

    /**
     * EFFECTS: Displays expenses filtered by category.
     */
    private void displayExpensesByCategory() {
        String[] categories = { "FOOD", "CLOTHING", "EDUCATION", "HOUSING", "ENTERTAINMENT", "OTHER" };
        String selectedCategory = (String) JOptionPane.showInputDialog(
                this, "Select a category:", "Filter by Category",
                JOptionPane.QUESTION_MESSAGE, getStandardIcon(), categories, categories[0]);

        if (selectedCategory == null) {
            return; // User canceled
        }

        ExpenseCategory category = ExpenseCategory.valueOf(selectedCategory);
        List<Expense> filteredExpenses = budget.getListWithCategory(category);

        displayExpensesTable(filteredExpenses, "Filtered Expenses: " + category);
    }

    /**
     * EFFECTS: Displays spending breakdown by category using an ASCII bar chart
     * with proper alignment.
     */
    private void displaySpendingBreakdown() {
        if (budget.getTotalAmountSpend() == 0) {
            JOptionPane.showMessageDialog(this, "No expenses recorded yet.");
            return;
        }

        StringBuilder sb = new StringBuilder("<html><pre>Spending breakdown:<br>");

        int maxCategoryLength = 12; // Adjust for proper spacing

        for (ExpenseCategory category : ExpenseCategory.values()) {
            double categoryAmount = budget.getExpenseAmountWithCategory(category);
            if (categoryAmount > 0) {
                double percentage = (categoryAmount / budget.getTotalAmountSpend()) * 100;
                int barLength = (int) (percentage / 5); // Scale bar length (adjust as needed)

                // Ensuring categories align properly by padding with spaces
                String formattedCategory = String.format("%-" + maxCategoryLength + "s", category.toString());

                sb.append(formattedCategory)
                        .append(" | ")
                        .append("<font style='background-color:black;color:black;'>")
                        .append("█".repeat(barLength))
                        .append("</font>")
                        .append(String.format(" (%.2f%%, $%.2f)<br>", percentage, categoryAmount));
            }
        }

        sb.append("</pre></html>");

        JOptionPane.showMessageDialog(this, sb.toString(), "Spending Breakdown", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * EFFECTS: Saves the current budget to a file and displays a confirmation
     * message.
     */
    private void saveBudget() {
        if (budget == null) {
            JOptionPane.showMessageDialog(this, "No budget set. Please set a budget first.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            JsonWriter jsonWriter = new JsonWriter("./data/budget.json");
            jsonWriter.open();
            jsonWriter.write(budget);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Your budget has been saved successfully!", "Save Budget",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error: Unable to save budget.", "Save Budget",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * EFFECTS: Asks the user whether they want to save the budget before exiting.
     * If "Yes", saves the budget. If "No", exits without saving. If "Cancel", does
     * nothing.
     */
    private void promptSaveBeforeExit() {

        int choice = JOptionPane.showConfirmDialog(this,
                "Would you like to save your budget before exiting?",
                "Save Before Exit",
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                getStandardIcon());

        if (choice == JOptionPane.YES_OPTION) {
            saveBudget();
            printEventLog();
            System.exit(0);
        } else if (choice == JOptionPane.NO_OPTION) {
            printEventLog();
            System.exit(0);
        }
    }

    /**
     * MODIFIES: budget
     * EFFECTS: Prompts the user to select an expense from the list and removes it
     * from the budget.
     * Updates remaining budget and UI. Does nothing if no expense exists or user
     * cancels.
     */
    private void handleRemoveExpense() {
        List<Expense> expenses = budget.getExpenseList();

        if (expenses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No expenses to remove.");
            return;
        }

        String[] options = buildExpenseOptions(expenses);

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Select an expense to remove:",
                "Remove Expense",
                JOptionPane.PLAIN_MESSAGE,
                getStandardIcon(),
                options,
                options[0]);

        if (selected != null) {
            int selectedIndex = Integer.parseInt(selected.split("\\.")[0]) - 1;
            budget.removeExpense(selectedIndex);
            JOptionPane.showMessageDialog(this, "Expense removed. Remaining budget: $" + budget.getAmountRemaining());
            budgetStatusLabel.setText("Remaining budget: $" + budget.getAmountRemaining());
        }
    }

    /**
     * EFFECTS: Builds and returns an array of formatted strings for each expense in
     * the list.
     */
    private String[] buildExpenseOptions(List<Expense> expenses) {
        String[] options = new String[expenses.size()];
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            options[i] = (i + 1) + ". " + e.getExpenseName() + " - $" + e.getExpenseAmount()
                    + " (" + e.getExpenseCategory() + ")";
        }
        return options;
    }

    /**
     * EFFECTS: Loads and returns a resized version of the application icon (60x60).
     */
    private ImageIcon getStandardIcon() {
        ImageIcon originalIcon = new ImageIcon("./data/logo.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    /**
     * EFFECTS: Prints all logged events to the console using EventLog.
     */
    private void printEventLog() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.toString());
        }
    }
}
