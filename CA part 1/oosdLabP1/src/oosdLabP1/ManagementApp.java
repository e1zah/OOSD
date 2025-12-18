package oosdLabP1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ManagementApp extends JFrame implements ActionListener {

    JMenu userMenu, viewMenu;
    JMenuItem signUpItem, logInItem, logOutItem, quitItem;

    private ArrayList<User> users = new ArrayList<>();
    private User currentUser = null;

    private JTextArea displayArea;

    public ManagementApp() {
        super("Management Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= MENUS ======================
        userMenu = new JMenu("User");
        userMenu.setMnemonic('U');

        signUpItem = new JMenuItem("Sign Up");
        signUpItem.setMnemonic('S');
        signUpItem.addActionListener(this);

        logInItem = new JMenuItem("Log In");
        logInItem.setMnemonic('L');
        logInItem.addActionListener(this);

        logOutItem = new JMenuItem("Log Out");
        logOutItem.setMnemonic('O');
        logOutItem.addActionListener(this);
        logOutItem.setEnabled(false);

        quitItem = new JMenuItem("Quit");
        quitItem.setMnemonic('Q');
        quitItem.addActionListener(this);

        userMenu.add(signUpItem);
        userMenu.add(logInItem);
        userMenu.add(logOutItem);
        userMenu.addSeparator();
        userMenu.add(quitItem);

        viewMenu = new JMenu("View");
        viewMenu.setMnemonic('V');
        viewMenu.setEnabled(false);

        JMenuBar mb = new JMenuBar();
        mb.add(userMenu);
        mb.add(viewMenu);
        setJMenuBar(mb);

        // ================= TEXT AREA ======================
        displayArea = new JTextArea(12, 40);
        displayArea.setEditable(false);

        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        setSize(500, 350);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Handle all menu clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == signUpItem) signUpDialog();
        else if (src == logInItem) logInDialog();
        else if (src == logOutItem) logOut();
        else if (src == quitItem) System.exit(0);
    }

    // ================= SIGN UP ======================
    private void signUpDialog() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        String[] types = {"Option 1", "Option 2", "Option 3"};
        JComboBox<String> typeBox = new JComboBox<>(types);

        int result = JOptionPane.showConfirmDialog(
                this,
                new Object[]{"Username:", usernameField,
                        "Password:", passwordField,
                        "User Type:", typeBox},
                "Sign Up",
                JOptionPane.OK_CANCEL_OPTION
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
                    JOptionPane.showMessageDialog(this,
                            "The same account name already exists");
                    return;
                }
            }

            users.add(new User(username, password, type));
            JOptionPane.showMessageDialog(this, "User created successfully!");
        }
    }

    // ================= LOG IN ======================
    private void logInDialog() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        int result = JOptionPane.showConfirmDialog(
                this,
                new Object[]{"Username:", usernameField,
                        "Password:", passwordField},
                "Log In",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            for (User u : users) {
                if (u.getUsername().equals(username)
                        && u.getPassword().equals(password)) {

                    currentUser = u;
                    displayArea.setText("Welcome " + currentUser.getUsername());
                    viewMenu.setEnabled(true);

                    logOutItem.setEnabled(true);
                    logInItem.setEnabled(false);
                    signUpItem.setEnabled(false);

                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Invalid user name or password");
        }
    }

    // ================= LOG OUT ======================
    private void logOut() {
        currentUser = null;

        displayArea.setText("");

        viewMenu.setEnabled(false);
        logOutItem.setEnabled(false);
        logInItem.setEnabled(true);
        signUpItem.setEnabled(true);
    }

    public static void main(String[] args) {
        new ManagementApp();
    }
}

