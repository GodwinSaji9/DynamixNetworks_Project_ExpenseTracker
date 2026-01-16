import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ExpenseTracker extends JFrame {
    private DefaultTableModel tableModel;
    private JTable transactionTable;
    private JLabel balanceLabel, incomeLabel, expenseLabel;
    private List<Transaction> transactions;
    
    private JTextField descriptionField, amountField;
    private JComboBox<String> categoryCombo;
    private ButtonGroup typeGroup;
    private JRadioButton incomeRadio, expenseRadio;
    private JSpinner dateSpinner;

    public ExpenseTracker() {
        transactions = new ArrayList<>();
        initializeUI();
        setTitle("Expense Tracker");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        updateSummary();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        
        // Top Panel - Summary
        add(createSummaryPanel(), BorderLayout.NORTH);
        
        // Center Panel - Transaction Table
        add(createTablePanel(), BorderLayout.CENTER);
        
        // Bottom Panel - Add Transaction Form
        add(createFormPanel(), BorderLayout.SOUTH);
    }

    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(240, 240, 240));

        JLabel title = new JLabel("Financial Summary", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        JPanel summaryBox = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        summaryBox.setBackground(new Color(240, 240, 240));

        balanceLabel = new JLabel("Balance: $0.00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        balanceLabel.setForeground(new Color(33, 150, 243));

        incomeLabel = new JLabel("Income: $0.00");
        incomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        incomeLabel.setForeground(new Color(76, 175, 80));

        expenseLabel = new JLabel("Expenses: $0.00");
        expenseLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        expenseLabel.setForeground(new Color(244, 67, 54));

        summaryBox.add(balanceLabel);
        summaryBox.add(incomeLabel);
        summaryBox.add(expenseLabel);

        panel.add(title, BorderLayout.NORTH);
        panel.add(summaryBox, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Transaction History");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Create table
        String[] columns = {"Date", "Type", "Category", "Description", "Amount"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        transactionTable = new JTable(tableModel);
        transactionTable.setRowHeight(25);
        transactionTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        transactionTable.getColumnModel().getColumn(1).setPreferredWidth(80);
        transactionTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        transactionTable.getColumnModel().getColumn(3).setPreferredWidth(300);
        transactionTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(transactionTable);

        // Report buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton dailyBtn = new JButton("Daily Report");
        JButton monthlyBtn = new JButton("Monthly Report");
        JButton yearlyBtn = new JButton("Yearly Report");
        JButton clearBtn = new JButton("Clear All");
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setBackground(new Color(244, 67, 54));
        clearBtn.setOpaque(true);
        clearBtn.setBorderPainted(false);

        dailyBtn.addActionListener(e -> generateReport("daily"));
        monthlyBtn.addActionListener(e -> generateReport("monthly"));
        yearlyBtn.addActionListener(e -> generateReport("yearly"));
        clearBtn.addActionListener(e -> clearTransactions());

        buttonPanel.add(dailyBtn);
        buttonPanel.add(monthlyBtn);
        buttonPanel.add(yearlyBtn);
        buttonPanel.add(clearBtn);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(249, 249, 249));

        JLabel title = new JLabel("Add Transaction");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));

        JPanel formGrid = new JPanel(new GridBagLayout());
        formGrid.setBackground(new Color(249, 249, 249));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Date
        gbc.gridx = 0; gbc.gridy = 0;
        formGrid.add(new JLabel("Date:"), gbc);
        
        gbc.gridx = 1;
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setPreferredSize(new Dimension(200, 25));
        formGrid.add(dateSpinner, gbc);

        // Type
        gbc.gridx = 0; gbc.gridy = 1;
        formGrid.add(new JLabel("Type:"), gbc);
        
        gbc.gridx = 1;
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typePanel.setBackground(new Color(249, 249, 249));
        typeGroup = new ButtonGroup();
        incomeRadio = new JRadioButton("Income", true);
        expenseRadio = new JRadioButton("Expense");
        incomeRadio.setBackground(new Color(249, 249, 249));
        expenseRadio.setBackground(new Color(249, 249, 249));
        typeGroup.add(incomeRadio);
        typeGroup.add(expenseRadio);
        typePanel.add(incomeRadio);
        typePanel.add(expenseRadio);
        formGrid.add(typePanel, gbc);

        // Category
        gbc.gridx = 0; gbc.gridy = 2;
        formGrid.add(new JLabel("Category:"), gbc);
        
        gbc.gridx = 1;
        String[] categories = {"Food", "Rent", "Entertainment", "Transportation", 
                               "Utilities", "Healthcare", "Salary", "Business", "Other"};
        categoryCombo = new JComboBox<>(categories);
        categoryCombo.setPreferredSize(new Dimension(200, 25));
        formGrid.add(categoryCombo, gbc);

        // Description
        gbc.gridx = 0; gbc.gridy = 3;
        formGrid.add(new JLabel("Description:"), gbc);
        
        gbc.gridx = 1;
        descriptionField = new JTextField(20);
        descriptionField.setPreferredSize(new Dimension(200, 25));
        formGrid.add(descriptionField, gbc);

        // Amount
        gbc.gridx = 0; gbc.gridy = 4;
        formGrid.add(new JLabel("Amount:"), gbc);
        
        gbc.gridx = 1;
        amountField = new JTextField(20);
        amountField.setPreferredSize(new Dimension(200, 25));
        formGrid.add(amountField, gbc);

        // Add button
        gbc.gridx = 1; gbc.gridy = 5;
        JButton addBtn = new JButton("Add Transaction");
        addBtn.setForeground(Color.WHITE);
        addBtn.setBackground(new Color(76, 175, 80));
        addBtn.setOpaque(true);
        addBtn.setBorderPainted(false);
        addBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addBtn.setPreferredSize(new Dimension(200, 30));
        addBtn.addActionListener(e -> addTransaction());
        formGrid.add(addBtn, gbc);

        panel.add(title, BorderLayout.NORTH);
        panel.add(formGrid, BorderLayout.CENTER);

        return panel;
    }

    private void addTransaction() {
        try {
            String type = incomeRadio.isSelected() ? "Income" : "Expense";
            String category = (String) categoryCombo.getSelectedItem();
            String description = descriptionField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());
            
            java.util.Date date = (java.util.Date) dateSpinner.getValue();
            LocalDate localDate = new java.sql.Date(date.getTime()).toLocalDate();
            String dateStr = localDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            if (description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a description", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Transaction t = new Transaction(dateStr, type, category, description, amount);
            transactions.add(t);
            
            tableModel.addRow(new Object[]{
                dateStr, type, category, description, String.format("$%.2f", amount)
            });

            updateSummary();
            clearForm();

            JOptionPane.showMessageDialog(this, "Transaction added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        descriptionField.setText("");
        amountField.setText("");
        dateSpinner.setValue(new java.util.Date());
        incomeRadio.setSelected(true);
        categoryCombo.setSelectedIndex(0);
    }

    private void updateSummary() {
        double totalIncome = transactions.stream()
            .filter(t -> t.getType().equals("Income"))
            .mapToDouble(Transaction::getAmount)
            .sum();

        double totalExpense = transactions.stream()
            .filter(t -> t.getType().equals("Expense"))
            .mapToDouble(Transaction::getAmount)
            .sum();

        double balance = totalIncome - totalExpense;

        balanceLabel.setText(String.format("Balance: $%.2f", balance));
        incomeLabel.setText(String.format("Income: $%.2f", totalIncome));
        expenseLabel.setText(String.format("Expenses: $%.2f", totalExpense));
    }

    private void generateReport(String period) {
        LocalDate now = LocalDate.now();
        List<Transaction> filteredTransactions = new ArrayList<>();

        for (Transaction t : transactions) {
            LocalDate transDate = LocalDate.parse(t.getDate());
            
            boolean include = false;
            if (period.equals("daily") && transDate.equals(now)) {
                include = true;
            } else if (period.equals("monthly") && 
                       transDate.getMonth() == now.getMonth() && 
                       transDate.getYear() == now.getYear()) {
                include = true;
            } else if (period.equals("yearly") && transDate.getYear() == now.getYear()) {
                include = true;
            }
            
            if (include) {
                filteredTransactions.add(t);
            }
        }

        double income = filteredTransactions.stream()
            .filter(t -> t.getType().equals("Income"))
            .mapToDouble(Transaction::getAmount)
            .sum();

        double expense = filteredTransactions.stream()
            .filter(t -> t.getType().equals("Expense"))
            .mapToDouble(Transaction::getAmount)
            .sum();

        String periodName = period.substring(0, 1).toUpperCase() + period.substring(1);
        String periodLabel = period.equals("daily") ? now.toString() : 
                           period.equals("monthly") ? now.getMonth() + " " + now.getYear() :
                           String.valueOf(now.getYear());

        // Build detailed report
        StringBuilder report = new StringBuilder();
        report.append("=".repeat(60)).append("\n");
        report.append(String.format("%s REPORT\n", periodName.toUpperCase()));
        report.append("=".repeat(60)).append("\n\n");
        report.append(String.format("Period: %s\n", periodLabel));
        report.append(String.format("Generated: %s\n\n", LocalDate.now()));
        report.append("-".repeat(60)).append("\n");
        report.append(String.format("Total Transactions: %d\n", filteredTransactions.size()));
        report.append(String.format("Total Income:       $%.2f\n", income));
        report.append(String.format("Total Expenses:     $%.2f\n", expense));
        report.append(String.format("Net Balance:        $%.2f\n", income - expense));
        report.append("-".repeat(60)).append("\n\n");
        
        if (!filteredTransactions.isEmpty()) {
            report.append("TRANSACTION DETAILS:\n\n");
            report.append(String.format("%-12s %-10s %-15s %-25s %10s\n", 
                "Date", "Type", "Category", "Description", "Amount"));
            report.append("-".repeat(60)).append("\n");
            
            for (Transaction t : filteredTransactions) {
                report.append(String.format("%-12s %-10s %-15s %-25s $%9.2f\n",
                    t.getDate(),
                    t.getType(),
                    t.getCategory(),
                    t.getDescription().length() > 25 ? 
                        t.getDescription().substring(0, 22) + "..." : t.getDescription(),
                    t.getAmount()));
            }
        } else {
            report.append("No transactions found for this period.\n");
        }
        
        report.append("\n").append("=".repeat(60)).append("\n");

        // Show dialog with view and download options
        String[] options = {"View", "Download", "Cancel"};
        int choice = JOptionPane.showOptionDialog(this,
            "Choose an action for the " + periodName + " Report:",
            periodName + " Report",
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);

        if (choice == 0) {
            // View report
            JTextArea textArea = new JTextArea(report.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(650, 400));
            JOptionPane.showMessageDialog(this, scrollPane, 
                periodName + " Report", JOptionPane.INFORMATION_MESSAGE);
        } else if (choice == 1) {
            // Download report
            downloadReport(report.toString(), periodName, periodLabel);
        }
    }

    private void downloadReport(String reportContent, String periodName, String periodLabel) {
        JFileChooser fileChooser = new JFileChooser();
        String fileName = String.format("%s_Report_%s.txt", 
            periodName, 
            periodLabel.replace(" ", "_").replace(",", ""));
        fileChooser.setSelectedFile(new java.io.File(fileName));
        
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            java.io.File file = fileChooser.getSelectedFile();
            try (java.io.FileWriter writer = new java.io.FileWriter(file)) {
                writer.write(reportContent);
                JOptionPane.showMessageDialog(this,
                    "Report saved successfully to:\n" + file.getAbsolutePath(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (java.io.IOException e) {
                JOptionPane.showMessageDialog(this,
                    "Error saving report: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearTransactions() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete all transactions?\nThis action cannot be undone.",
            "Clear Transactions",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            transactions.clear();
            tableModel.setRowCount(0);
            updateSummary();
            JOptionPane.showMessageDialog(this, "All transactions cleared!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Transaction class
    static class Transaction {
        private String date;
        private String type;
        private String category;
        private String description;
        private double amount;

        public Transaction(String date, String type, String category, 
                         String description, double amount) {
            this.date = date;
            this.type = type;
            this.category = category;
            this.description = description;
            this.amount = amount;
        }

        public String getDate() { return date; }
        public String getType() { return type; }
        public String getCategory() { return category; }
        public String getDescription() { return description; }
        public double getAmount() { return amount; }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new ExpenseTracker().setVisible(true);
        });
    }
}