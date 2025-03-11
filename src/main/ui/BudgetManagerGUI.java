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
        noButton.addActionListener(e -> handleNoClick());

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

    // MODIFIES: this
    // EFFECTS: Prompts user to enter a new budget, updates budget label and menu
    private void handleNoClick() {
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
                "View remaining budget",
                "Save budget",
                "Quit"
        };

        menuDropdown = new JComboBox<>(menuOptions);
        menuDropdown.setAlignmentX(CENTER_ALIGNMENT);
        menuPanel.add(menuDropdown);
        return menuPanel;

    }

}
