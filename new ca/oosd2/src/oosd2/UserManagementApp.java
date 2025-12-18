package oosd2;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class User {
    private String username;
    private String password;
    private String userType;

    public User(String username, String password, String userType) {
        this.username = username;
        this.password = password;
        this.userType = userType;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getUserType() { return userType; }
}

public class UserManagementApp extends JFrame {

    private ArrayList<User> users = new ArrayList<>();
    private User loggedInUser = null;

    private JMenu viewMenu;
    private JLabel welcomeLabel = new JLabel(" ");

    public static final String DEFAULT_USERNAME = "admin";
    public static final String DEFAULT_PASSWORD = "123";

    public UserManagementApp() {
        setTitle("Management Application");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // User Menu
        JMenu userMenu = new JMenu("User");
        userMenu.setMnemonic(KeyEvent.VK_U);
        menuBar.add(userMenu);

        JMenuItem signUpItem = new JMenuItem("Sign Up");
        signUpItem.addActionListener(e -> signUp());
        userMenu.add(signUpItem);

        JMenuItem logInItem = new JMenuItem("Log In");
        logInItem.addActionListener(e -> logIn());
        userMenu.add(logInItem);

        JMenuItem logOutItem = new JMenuItem("Log Out");
        logOutItem.addActionListener(e -> logOut());
        userMenu.add(logOutItem);

        JMenuItem quitItem = new JMenuItem("Quit");
        quitItem.addActionListener(e -> System.exit(0));
        userMenu.add(quitItem);

        // View Menu
        viewMenu = new JMenu("View");
        viewMenu.setMnemonic(KeyEvent.VK_V);
        viewMenu.setEnabled(false);
        menuBar.add(viewMenu);

        JMenuItem displayUsersItem = new JMenuItem("Display All Users");
        displayUsersItem.addActionListener(e -> displayAllUsers());
        viewMenu.add(displayUsersItem);

        JMenuItem searchUserItem = new JMenuItem("Search User");
        searchUserItem.addActionListener(e -> searchUser());
        viewMenu.add(searchUserItem);

        JMenuItem myDetailsItem = new JMenuItem("My Details");
        myDetailsItem.addActionListener(e -> showMyDetails());
        viewMenu.add(myDetailsItem);

        // Welcome Label
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(welcomeLabel, BorderLayout.CENTER);
    }

    private void signUp() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        String[] options = {"Option 1", "Option 2", "Option 3"};
        JComboBox<String> userTypeBox = new JComboBox<>(options);

        Object[] message = {
                "Username:", usernameField,
                "Password:", passwordField,
                "User Type:", userTypeBox
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Sign Up", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String userType = (String) userTypeBox.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username and password cannot be empty.");
                return;
            }

            for (User u : users) {
                if (u.getUsername().equals(username)) {
                    JOptionPane.showMessageDialog(this, "The same account name already exists");
                    return;
                }
            }

            users.add(new User(username, password, userType));
            JOptionPane.showMessageDialog(this, "User registered successfully!");
        }
    }

    private void logIn() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        Object[] message = {
                "Username:", usernameField,
                "Password:", passwordField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Log In", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            // ---- ADMIN LOGIN ----
            if (username.equals(DEFAULT_USERNAME) && password.equals(DEFAULT_PASSWORD)) {
                loggedInUser = new User(DEFAULT_USERNAME, DEFAULT_PASSWORD, "Admin");
                welcomeLabel.setText("Welcome, Admin!");
                viewMenu.setEnabled(true);
                return;
            }

            // ---- NORMAL USER LOGIN ----
            for (User u : users) {
                if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                    loggedInUser = u;
                    welcomeLabel.setText("Welcome, " + u.getUsername() + "!");
                    viewMenu.setEnabled(true);
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Invalid user name or password");
        }
    }

    private void logOut() {
        loggedInUser = null;
        welcomeLabel.setText(" ");
        viewMenu.setEnabled(false);
    }

    private void displayAllUsers() {
        String[] columnNames = {"Username", "User Type"};
        String[][] data = new String[users.size()][2];

        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).getUsername();
            data[i][1] = users.get(i).getUserType();
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        JOptionPane.showMessageDialog(this, scrollPane, "All Users", JOptionPane.INFORMATION_MESSAGE);
    }

    private void searchUser() {
        String searchName = JOptionPane.showInputDialog(this, "Enter username to search:");
        if (searchName == null || searchName.trim().isEmpty()) return;

        for (User u : users) {
            if (u.getUsername().equals(searchName.trim())) {
                JOptionPane.showMessageDialog(this,
                        "Username: " + u.getUsername() +
                                "\nUser Type: " + u.getUserType(),
                        "User Found", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "User not found.");
    }

    private void showMyDetails() {
        if (loggedInUser != null) {
            JOptionPane.showMessageDialog(this,
                    "Username: " + loggedInUser.getUsername() +
                            "\nUser Type: " + loggedInUser.getUserType(),
                    "My Details", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        UserManagementApp win = new UserManagementApp();
        win.setVisible(true);
    }
}
