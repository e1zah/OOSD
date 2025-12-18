import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class BookApp extends JFrame {

    public BookApp() {
        super("Book Information");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        JPanel panel1 = new JPanel(new FlowLayout());
        panel1.setBorder(BorderFactory.createTitledBorder("Order Header"));

        JLabel lblOrderNumber = new JLabel("Order Number: ");
        JTextField txtOrderNumber = new JTextField(10);

        JLabel lblOrderLine = new JLabel("Order Line: ");
        JTextField txtOrderLine = new JTextField(10);

        panel1.add(lblOrderNumber);
        panel1.add(txtOrderNumber);
        panel1.add(lblOrderLine);
        panel1.add(txtOrderLine);

      
        JPanel panel2 = new JPanel(new FlowLayout());
        panel2.setBorder(BorderFactory.createEtchedBorder());

        JButton btnAddOrder = new JButton("Add Order");
        JButton btnRemoveOrder = new JButton("Remove Order");

        panel2.add(btnAddOrder);
        panel2.add(btnRemoveOrder);

      
        add(panel1, BorderLayout.NORTH);
        add(panel2, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        new BookApp();
    }
}
