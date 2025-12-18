import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CheckBoxHandlingEvents extends JFrame {

    public CheckBoxHandlingEvents() {
        super("CheckBox Example");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JCheckBox cb1 = new JCheckBox("SMS");
        JCheckBox cb2 = new JCheckBox("Email");

        cb1.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                boolean selected = cb1.isSelected();
                if (selected) {
                    System.out.println("SMS is selected");
                } else {
                    System.out.println("SMS is deselected");
                }
            }
        });

        cb2.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                boolean selected = cb2.isSelected(); // ✅ fixed here
                if (selected) {
                    System.out.println("Email is selected");
                } else {
                    System.out.println("Email is deselected");
                }
            }
        });

        add(cb1);
        add(cb2);
        setSize(300, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CheckBoxHandlingEvents();
    }
}
