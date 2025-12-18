import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class PizzaMenu extends JFrame implements ActionListener {

    private JButton addbtn, cancelbtn, completebtn;
    private JComboBox<String> comboBox, drinkBox;
    private JList<String> toppingList;
    private JTextArea textArea;

    public PizzaMenu() {
        super("Pizza Menu");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        DefaultComboBoxModel<String> sizeModel = new DefaultComboBoxModel<>();
        sizeModel.addElement("Small");
        sizeModel.addElement("Medium");
        sizeModel.addElement("Large");
        sizeModel.addElement("X-Large");
        comboBox = new JComboBox<>(sizeModel);

        JPanel comboPanel = new JPanel();
        comboPanel.add(new JLabel("Select Size:"));
        comboPanel.add(comboBox);
        comboPanel.setBorder(new TitledBorder("Pizza Size"));

        DefaultListModel<String> toppingListModel = new DefaultListModel<>();
        toppingListModel.addElement("Cheese");
        toppingListModel.addElement("Red Onion");
        toppingListModel.addElement("Pineapple");

        toppingList = new JList<>(toppingListModel);
        toppingList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        toppingList.setVisibleRowCount(toppingListModel.size());

        JScrollPane toppingScroll = new JScrollPane(toppingList);
        JPanel toppingPanel = new JPanel();
        toppingPanel.add(new JLabel("Select Toppings:"));
        toppingPanel.add(toppingScroll);
        toppingPanel.setBorder(new TitledBorder("Available Toppings"));

        DefaultComboBoxModel<String> drinkModel = new DefaultComboBoxModel<>();
        drinkModel.addElement("Small");
        drinkModel.addElement("Medium");
        drinkModel.addElement("Large");
        drinkModel.addElement("X-Large");
        drinkBox = new JComboBox<>(drinkModel);

        JPanel drinkPanel = new JPanel();
        drinkPanel.add(new JLabel("Select Drink:"));
        drinkPanel.add(drinkBox);
        drinkPanel.setBorder(new TitledBorder("Drinks"));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 1)); 
        centerPanel.add(toppingPanel);
        centerPanel.add(drinkPanel);

        add(comboPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        addbtn = new JButton("Add Order");
        completebtn = new JButton("Complete Order");
        cancelbtn = new JButton("Cancel Order");

        addbtn.addActionListener(this);
        completebtn.addActionListener(this);
        cancelbtn.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addbtn);
        buttonPanel.add(completebtn);
        buttonPanel.add(cancelbtn);

        textArea = new JTextArea(10, 30);
        textArea.setEditable(false);

        JScrollPane textScroll = new JScrollPane(textArea);

        JPanel southPanel = new JPanel();
        southPanel.setLayout(new BorderLayout());
        southPanel.add(buttonPanel, BorderLayout.NORTH);
        southPanel.add(textScroll, BorderLayout.CENTER);

        add(southPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Cancel Order")) {
            textArea.setText("Order cancelled\n");
        } else if (command.equals("Add Order")) {
            String str = "Pizza Size: " + comboBox.getSelectedItem() + "\nToppings: ";
            for (String topping : toppingList.getSelectedValuesList()) {
                str += topping + " ";
            }
            str += "\nDrink: " + drinkBox.getSelectedItem() + "\n\n";
            textArea.append(str);
        } else if (command.equals("Complete Order")) {
            textArea.append("Order completed!\n\n");
        }
    }

    public static void main(String[] args) {
        PizzaMenu win = new PizzaMenu();
        win.setSize(500, 500);
        win.setVisible(true);
    }
}

