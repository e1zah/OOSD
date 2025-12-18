import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.TitledBorder;

public class ToDoList extends JFrame implements ActionListener {
    JLabel Lb;
    JTextField tf;
    JButton addbtn, savebtn, nextbtn, previousbtn;
    JPanel toppnl, bottompnl;

    ArrayList<String> ToDoList = new ArrayList<>();
    int currentTask = -1;

    public ToDoList() {
        super("To Do List");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(400, 200);
        this.setLayout(new BorderLayout());

        // Components
        Lb = new JLabel("Task:");
        tf = new JTextField(15);

        addbtn = new JButton("Add");
        savebtn = new JButton("Save");
        nextbtn = new JButton("Next");
        previousbtn = new JButton("Previous");

        // Add listeners
        addbtn.addActionListener(this);
        savebtn.addActionListener(this);
        nextbtn.addActionListener(this);
        previousbtn.addActionListener(this);

        // Panels
        toppnl = new JPanel();
        bottompnl = new JPanel();

        toppnl.setBorder(new TitledBorder("Task Info"));
        bottompnl.setBorder(new BevelBorder(BevelBorder.LOWERED));

        toppnl.add(Lb);
        toppnl.add(tf);

        bottompnl.add(addbtn);
        bottompnl.add(savebtn);
        bottompnl.add(previousbtn);
        bottompnl.add(nextbtn);

        add(toppnl, BorderLayout.NORTH);
        add(bottompnl, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("Add")) {
            tf.setText("");
        } else if (cmd.equals("Save")) {
            String task = tf.getText().trim();
            if (!task.isEmpty()) {
                ToDoList.add(task);
                currentTask = ToDoList.size() - 1;
                JOptionPane.showMessageDialog(this, "Task saved!");
            }
        } else if (cmd.equals("Previous")) {
            if (currentTask > 0) {
                currentTask--;
                tf.setText(ToDoList.get(currentTask));
            } else {
                JOptionPane.showMessageDialog(this, "No previous task!");
            }
        } else if (cmd.equals("Next")) {
            if (currentTask < ToDoList.size() - 1) {
                currentTask++;
                tf.setText(ToDoList.get(currentTask));
            } else {
                JOptionPane.showMessageDialog(this, "No next task!");
            }
        }
    }

    public static void main(String[] args) {
        new ToDoList();
    }
}

