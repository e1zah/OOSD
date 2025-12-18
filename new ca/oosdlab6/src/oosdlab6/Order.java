package oosdlab6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Order extends JFrame implements ActionListener {
    JMenu userMenu, orderMenu, settingMenu;
    JMenuItem signInItem, logoutItem, placeOrderItem, setDiscountItem;

    static final String ADMIN = "Admin";
    static final String PASSWORD = "123";

    private boolean isAdmin = false;
    private boolean isSignedIn = false;
    private String currentUser = "";
    private double discount = 0;

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<OrderItem> orders = new ArrayList<>();

    private JTextArea textArea;

    public Order() {
        super("Order Management App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        userMenu = new JMenu("User");
        orderMenu = new JMenu("Order");
        settingMenu = new JMenu("Setting");
        orderMenu.setEnabled(false);
        settingMenu.setEnabled(false);

        signInItem = new JMenuItem("Sign In");
        signInItem.addActionListener(this);
        logoutItem = new JMenuItem("Log Out");
        logoutItem.addActionListener(this);

        placeOrderItem = new JMenuItem("Place Order");
        placeOrderItem.addActionListener(this);
        setDiscountItem = new JMenuItem("Set Discount");
        setDiscountItem.addActionListener(this);

        userMenu.add(signInItem);
        userMenu.add(logoutItem);
        orderMenu.add(placeOrderItem);
        settingMenu.add(setDiscountItem);

        JMenuBar mb = new JMenuBar();
        mb.add(userMenu);
        mb.add(orderMenu);
        mb.add(settingMenu);
        setJMenuBar(mb);

        textArea = new JTextArea(15, 50);
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "Sign In" -> signInDialog();
            case "Log Out" -> logout();
            case "Place Order" -> placeOrderDialog();
            case "Set Discount" -> setDiscountDialog();
        }
    }

    private void signInDialog() {
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        String message = "Enter your username and password:";
        int result = JOptionPane.showOptionDialog(this,
                new Object[]{message, userField, passField},
                "Login", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);

        if (result == JOptionPane.OK_OPTION) {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (username.equals(ADMIN) && password.equals(PASSWORD)) {
                isAdmin = true;
                isSignedIn = true;
                currentUser = username;
            } else {
                boolean found = false;
                for (User u : users) {
                    if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                        isSignedIn = true;
                        currentUser = username;
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    JOptionPane.showMessageDialog(this, "Invalid username or password");
                    return;
                }
            }

            updateMenuStates();
            textArea.append("👤 Logged in as: " + currentUser + "\n");
        }
    }

    private void logout() {
        isAdmin = false;
        isSignedIn = false;
        currentUser = "";
        orderMenu.setEnabled(false);
        settingMenu.setEnabled(false);
        signInItem.setEnabled(true);
        textArea.append("🚪 Logged out\n");
    }

    private void updateMenuStates() {
        orderMenu.setEnabled(true);
        signInItem.setEnabled(false);
        settingMenu.setEnabled(isAdmin);
    }

    private void placeOrderDialog() {
        JDialog dialog = new JDialog(this, "Place Order", true);
        dialog.setSize(500, 200);
        dialog.setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        JLabel nameLabel = new JLabel("Item Name:");
        JTextField nameField = new JTextField(15);
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField(7);
        JButton addBtn = new JButton("Add Item");

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(priceLabel);
        inputPanel.add(priceField);
        inputPanel.add(addBtn);

        JPanel totalPanel = new JPanel();
        JLabel totalLabel = new JLabel("Total: ");
        JTextField totalField = new JTextField(8);
        totalField.setEnabled(false);
        JLabel discountLabel = new JLabel("Discount: ");
        JTextField discountField = new JTextField(8);
        discountField.setEnabled(false);

        totalPanel.add(totalLabel);
        totalPanel.add(totalField);
        totalPanel.add(discountLabel);
        totalPanel.add(discountField);

        dialog.add(inputPanel, BorderLayout.NORTH);
        dialog.add(totalPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                String product = nameField.getText().trim();
                if (product.isEmpty()) throw new Exception();
                double price = Double.parseDouble(priceField.getText());
                if (price <= 0) throw new Exception();

                orders.add(new OrderItem(product, 1, currentUser));
                double total = totalField.getText().isEmpty() ? 0 : Double.parseDouble(totalField.getText());
                total += price;
                double disc = total * discount / 100;
                totalField.setText(String.valueOf(total));
                discountField.setText(String.valueOf(disc));

                textArea.append("📝 Order: " + product + " - " + price + "\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid input!");
            }
        });

        dialog.setVisible(true);
    }

    private void setDiscountDialog() {
        String input = JOptionPane.showInputDialog(this, "Enter discount %:");
        try {
            discount = Double.parseDouble(input);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid number!", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new Order();
    }
}

