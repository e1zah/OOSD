package oosdLabP1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ManagementApp extends JFrame implements ActionListener {

    // Menus
    private JMenu userMenu, viewMenu;
    private JMenuItem signUpItem, logInItem, logOutItem, quitItem;

    // Admin credentials
    public static final String DEFAULT_USERNAME = "admin";
    public static final String DEFAULT_PASSWORD = "123";

    private ArrayList<User> users = new ArrayList<>();
    private User currentUser = null;
    private boolean isAdmin = false;

    private JTextArea displayArea;
    private JLabel welcomeLabel = new JLabel(" ");

    public ManagementApp() {
        setTitle("Management Application");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ================= MENU BAR ==================
        userMenu = new JMenu("User");

        signUpItem = new JMenuItem("Sign Up");
        signUpItem.addActionListener(this);

        logInItem = new JMenuItem("Log In");
        logInItem.addActionListener(this);

        logOutItem = new JMenuItem("Log Out");
        logOutItem.addActionListener(this);
        logOutItem.setEnabled(false);

        quitItem = new JMenuItem("Quit");
        quitItem.addActionListener(this);

        userMenu.add(signUpItem);
        userMenu.add(logInItem);
        userMenu.add(logOutItem);
        userMenu.addSeparator();
        userMenu.add(quitItem);

        viewMenu = new JMenu("View");
        viewMenu.setEnabled(false);

        JMenuBar mb = new JMenuBar();
        mb.add(userMenu);
        mb.add(viewMenu);
        setJMenuBar(mb);

        // ================= CENTER TEXT AREA =================
        displayArea = new JTextArea(12, 40);
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // ================= TOP LABEL =================
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(welcomeLabel, BorderLayout.NORTH);

        setVisible(true);
    }

    // ================= MENU HANDLING ==================
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == signUpItem) signUpDialog();
        else if (src == logInItem) logInDialog();
        else if (src == logOutItem) logOut();
        else if (src == quitItem) System.exit(0);
    }

    // ================= SIGN UP ==================
    private void signUpDialog() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        String[] types = {"Option 1", "Option 2", "Option 3"};
        JComboBox<String> typeBox = new JComboBox<>(types);

        int result = JOptionPane.showConfirmDialog(
                this,
                new Object[] { "Username:", usernameField, "Password:", passwordField, "User Type:", typeBox },
                "Sign Up", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String type = (String) typeBox.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fields cannot be empty");
                return;
            }

            for (User u : users) {
                if (u.getUsername().equals(username)) {
                    JOptionPane.showMessageDialog(this, "The same account name already exists");
                    return;
                }
            }

            users.add(new User(username, password, type));
            JOptionPane.showMessageDialog(this, "User created successfully!");
        }
    }

    // ================= LOG IN ==================
    private void logInDialog() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        int result = JOptionPane.showConfirmDialog(
                this,
                new Object[] { "Username:", usernameField, "Password:", passwordField },
                "Log In", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            // Admin login
            if (username.equals(DEFAULT_USERNAME) && password.equals(DEFAULT_PASSWORD)) {
                isAdmin = true;
                currentUser = new User(username, password, "Admin");
                afterLogin();
                return;
            }

            // Normal user login
            for (User u : users) {
                if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                    isAdmin = false;
                    currentUser = u;
                    afterLogin();
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Invalid username or password");
        }
    }

    // ================= AFTER LOGIN ==================
    private void afterLogin() {
        viewMenu.setEnabled(true);
        logOutItem.setEnabled(true);
        logInItem.setEnabled(false);
        signUpItem.setEnabled(false);

        displayArea.setText("Welcome " + currentUser.getUsername());
        welcomeLabel.setText("Logged in as: " + currentUser.getUsername());
    }

    // ================= LOG OUT ==================
    private void logOut() {
        currentUser = null;
        isAdmin = false;

        viewMenu.setEnabled(false);
        logOutItem.setEnabled(false);
        logInItem.setEnabled(true);
        signUpItem.setEnabled(true);

        displayArea.setText("");
        welcomeLabel.setText(" ");
    }

    // ================= MAIN ==================
    public static void main(String[] args) {
        new ManagementApp();
    }
}



