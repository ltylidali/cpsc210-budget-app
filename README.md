# Budget Management Application

## Introduction
This project is a **budget management application** designed to help users track their spending and manage their finances effectively. It is useful for **anyone** who needs to **plan their expenses** or set a **monthly budget** for daily life. Personally, I developed this application to assist myself in organizing my own finances.

## Features
- The budget is managed on a **monthly basis**.
- Users can **set a total budget** for the month.
- Every expense can be **logged** with a category selection, such as:
  - **Food**
  - **Clothing**
  - **Education**
  - **Housing**
  - **Entertainment**, etc.
- Users can **track their remaining budget** and **visualize spending trends** *(e.g., using a chart)*.
- The app provides an **overview of spending habits** to help users make better financial decisions.    

## User Stories
### Phase 1: 

- As a user, I want to be able to add an expense to my total spending and categorize it.
- As a user, I want to be able to view a list of all my recorded expenses, including their categories and amounts.
- As a user, I want to be able to remove an expense from my spending list.
- As a user, I want to be able to check how much of my monthly budget remains.
- As a user, I want to be able to view a chart that shows the proportion of my spending.

### Phase 2: Data Persistence

- As a user, I want to be able to save my budget and expense records to a file so that I can reload them later.
- As a user, I want to be able to load my budget and expense records from a file so that I can resume my work exactly where I left off.

# Instructions for End User

- **Add a new expense:**  
  Select **"Add a new expense"** from the menu, click **"OK"**, and enter the **name, amount, and category** when prompted.

- **View expenses:**  
  Select **"Display expense records"**, then choose:
  - **Show all expenses** – View a table of all recorded expenses.
  - **Filter by category** – View expenses in a specific category.
  - **Show spending breakdown** – View an ASCII bar chart of spending proportions.

- **Save and Load Budget:**  
  - Select **"Save Budget"** to store your data.  
  - On startup, choose **"Yes"** to recover the last saved budget or **"No"** to start fresh.

- **Exit & Save Prompt:**  
  When closing the application, you’ll be asked if you want to save your budget before exiting.

## Phase 4: Task 2
```
Fri Mar 28 17:25:27 PDT 2025
New budget created: $5000.0

Fri Mar 28 17:25:40 PDT 2025
Expense added: Apple, $5.0, FOOD

Fri Mar 28 17:25:54 PDT 2025
Expense added: suit, $200.0, CLOTHING

Fri Mar 28 17:26:05 PDT 2025
Expense added: Rent, $1500.0, HOUSING

Fri Mar 28 17:26:10 PDT 2025
Expense removed: Apple, $5.0, FOOD
```

## Phase 4: Task 3
While the current design is functional and follows object-oriented principles, there are some improvements that could be made with more time. One potential refactoring would be to abstract common behaviors of BudgetManager and BudgetManagerGUI into a shared parent class or interface. Currently, they share similar logic (e.g., managing budget input, saving/loading data), but the duplication makes future maintenance harder.

The other one is that now one class has multiple responsibilities. For example, both BudgetManager and BudgetManagerGUI are handling user interaction and core logic at the same time. It might be better to separate the UI part from the logic, and put all the budget-related operations into a controller or a separate service class. That way, the code could be cleaner and more modular, and if I want to change the UI or add more features later (like exporting charts), it would be easier to do.