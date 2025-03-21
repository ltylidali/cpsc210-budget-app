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
