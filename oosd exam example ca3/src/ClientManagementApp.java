import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ClientManagementApp extends JFrame {

    // Login components
    private JTextField usernametf;
    private JPasswordField passwordtf;
    private JButton loginBtn, signupBtn;

    // Client management components
    private JTabbedPane tabs;
    private JPanel clientTab, accountTab, statisticTab;
    private JLabel lbTotalBalance;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField nametf, numbertf, accountNotf, balancetf;
    private JRadioButton savingRb, normalRb;
    private JTextArea txtArea;

    // Data storage
    private ArrayList<Client> clientList = new ArrayList<>();
    private ArrayList<Account> accountList = new ArrayList<>();
    private int currentClient = -1;

    // Dummy login
    private String savedUsername = "admin";
    private String savedPassword = "123";

    public ClientManagementApp() {
        super("Client Management App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        showLoginScreen();
    }

    // ------------------ LOGIN SCREEN ------------------
    private void showLoginScreen() {
        getContentPane().removeAll();
        setLayout(new FlowLayout());

        usernametf = new JTextField(20);
        passwordtf = new JPasswordField(20);
        loginBtn = new JButton("Login");
        signupBtn = new JButton("Signup");

        add(new JLabel("Username:"));
        add(usernametf);
        add(new JLabel("Password:"));
        add(passwordtf);
        add(loginBtn);
        add(signupBtn);

        // Login action
        loginBtn.addActionListener(e -> {
            String user = usernametf.getText();
            String pass = new String(passwordtf.getPassword());

            if (user.equals(savedUsername) && pass.equals(savedPassword)) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                showClientManagement();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        });

        // Signup action
        signupBtn.addActionListener(e -> {
            String newUser = JOptionPane.showInputDialog(this, "Enter new username:");
            if (newUser == null || newUser.isEmpty()) return;

            String newPass = JOptionPane.showInputDialog(this, "Enter new password:");
            if (newPass == null || newPass.isEmpty()) return;

            savedUsername = newUser;
            savedPassword = newPass;

            JOptionPane.showMessageDialog(this, "Sign up successful! You can now log in.");
            usernametf.setText("");
            passwordtf.setText("");
        });

        setSize(300, 200);
        setVisible(true);
    }
    private void login() {
        String user = usernametf.getText();
        String pass = new String(passwordtf.getPassword());

        if (user.equals(savedUsername) && pass.equals(savedPassword)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            showClientManagement();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password!");
        }
    }

    // ------------------ CLIENT MANAGEMENT ------------------
    private void showClientManagement() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        createMenu();

        clientTab = new JPanel();
        accountTab = new JPanel();
        statisticTab = new JPanel();

        tabs = new JTabbedPane();
        tabs.add(clientTab, "Client Info");
        tabs.add(accountTab, "Accounts");
        tabs.add(statisticTab, "Statistics");

        add(tabs, BorderLayout.CENTER);

        setupClientTab();
        setupAccountTab();
        setupStatisticTab();

        setSize(800, 600);
        revalidate();
        repaint();
    }

    // ------------------ CLIENT TAB ------------------
    private void setupClientTab() {
        clientTab.setLayout(new BorderLayout());

        JLabel nameLabel = new JLabel("Name:");
        JLabel phoneLabel = new JLabel("Phone:");

        nametf = new JTextField(20);
        numbertf = new JTextField(15);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton nextBtn = new JButton("Next");

        JPanel inputPanel = new JPanel();
        inputPanel.add(nameLabel);
        inputPanel.add(nametf);
        inputPanel.add(phoneLabel);
        inputPanel.add(numbertf);
        inputPanel.add(addBtn);
        inputPanel.add(updateBtn);
        inputPanel.add(nextBtn);

        String[] cols = {"Name", "Phone"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        clientTab.add(inputPanel, BorderLayout.NORTH);
        clientTab.add(new JScrollPane(table), BorderLayout.CENTER);

        // Table selection listener
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                currentClient = row;
                Client c = clientList.get(row);
                nametf.setText(c.getName());
                numbertf.setText(c.getNumber());
                txtArea.setText(c.getAccountsString());
                updateStatistic();
            }
        });

        // Add client
        addBtn.addActionListener(e -> {
            Client c = new Client(nametf.getText(), numbertf.getText());
            clientList.add(c);
            updateTable();
            currentClient = clientList.size() - 1;
            table.setRowSelectionInterval(currentClient, currentClient);
            updateStatistic();
        });

        // Update client
        updateBtn.addActionListener(e -> {
            if (currentClient == -1) {
                JOptionPane.showMessageDialog(this, "Select a client to update.");
                return;
            }
            Client c = clientList.get(currentClient);
            c.setName(nametf.getText());
            c.setNumber(numbertf.getText());
            updateTable();
            JOptionPane.showMessageDialog(this, "Client updated!");
        });

        // Next button
        nextBtn.addActionListener(e -> {
            if (clientList.size() == 0) return;
            currentClient = (currentClient + 1) % clientList.size();
            table.setRowSelectionInterval(currentClient, currentClient);
        });
    }

    // ------------------ ACCOUNT TAB ------------------
    private void setupAccountTab() {
        accountTab.setLayout(new BorderLayout());
        JPanel inputPanel = new JPanel();

        JLabel accLabel = new JLabel("Account No:");
        JLabel balLabel = new JLabel("Balance:");
        accountNotf = new JTextField(10);
        balancetf = new JTextField(10);
        savingRb = new JRadioButton("Saving");
        normalRb = new JRadioButton("Normal", true);
        ButtonGroup group = new ButtonGroup();
        group.add(savingRb);
        group.add(normalRb);
        JButton addBtn = new JButton("Add Account");

        txtArea = new JTextArea(10, 30);
        txtArea.setEditable(false);

        inputPanel.add(accLabel);
        inputPanel.add(accountNotf);
        inputPanel.add(balLabel);
        inputPanel.add(balancetf);
        inputPanel.add(savingRb);
        inputPanel.add(normalRb);
        inputPanel.add(addBtn);

        accountTab.add(inputPanel, BorderLayout.NORTH);
        accountTab.add(new JScrollPane(txtArea), BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            if (currentClient == -1) return;
            try {
                String accNo = accountNotf.getText();
                double balance = Double.parseDouble(balancetf.getText());
                boolean saving = savingRb.isSelected();
                Account a = new Account(accNo, balance, saving);
                accountList.add(a);
                clientList.get(currentClient).addAccount(a);
                txtArea.setText(clientList.get(currentClient).getAccountsString());
                accountNotf.setText("");
                balancetf.setText("");
                updateStatistic();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });
    }

    // ------------------ STATISTICS TAB ------------------
    private void setupStatisticTab() {
        statisticTab.setLayout(new FlowLayout());
        lbTotalBalance = new JLabel("Total balance of the client : 0");
        statisticTab.add(lbTotalBalance);
    }

    private void updateStatistic() {
        if (currentClient == -1) return;
        Client c = clientList.get(currentClient);
        double total = c.getTotalBalance();
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        lbTotalBalance.setText("Total balance of the client with the name: " + c.getName() + ": " + total + " | Date: " + df.format(new Date()));
    }

    // ------------------ MENU ------------------
    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> showLoginScreen());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(logoutItem);
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "Client Management App v1.0"));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    // ------------------ TABLE ------------------
    private void updateTable() {
        tableModel.setRowCount(0);
        for (Client c : clientList) {
            tableModel.addRow(new Object[]{c.getName(), c.getNumber()});
        }
    }

    public static void main(String[] args) {
        new ClientManagementApp();
    }
}

