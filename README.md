# Expense Tracker – Java Swing Application

# Overview
The Expense Tracker is a desktop based financial management application built using Java Swing. It allows users to record income and expenses, categorize transactions, view financial summaries, and generate detailed reports (daily, monthly, and yearly). The application is designed with a clean GUI and focuses on usability, accuracy, and basic financial insights.
This project is ideal for demonstrating:
•	Java Swing GUI development
•	Object-Oriented Programming (OOP)
•	Event-driven programming
•	Basic financial data handling and reporting

# Features
# Core Functionality
•	Add Income and Expense transactions
•	Categorize transactions (Food, Rent, Salary, Utilities, etc.)
•	Track transaction date, description, and amount
•	Automatically calculate:
o	Total Income
o	Total Expenses
o	Net Balance

# Transaction Management
•	View all transactions in a tabular format
•	Clear all transactions with confirmation
•	Input validation for amount and description

# Financial Reports
•	Daily Report
•	Monthly Report
•	Yearly Report
•	View reports in-app using a scrollable dialog
•	Download reports as .txt files
# User Interface
•	Modern Swing-based layout
•	System-native Look and Feel
•	Color-coded financial summary
•	Non-editable transaction table for data integrity

# Technologies Used
•	Java (JDK 8+)
•	Java Swing (GUI)
•	AWT Event Handling
•	Java Time API (LocalDate)
•	Collections Framework

# Validation & Error Handling
•	Prevents empty descriptions
•	Prevents zero or negative amounts
•	Displays user-friendly error dialogs
•	Confirms before deleting all transactions

# Sample Reports
Reports include:
•	Reporting period
•	Total transactions
•	Total income and expenses
•	Net balance
•	Detailed transaction breakdown
Reports are saved in plain text for easy portability.
