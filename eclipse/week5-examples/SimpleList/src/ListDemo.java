import javax.swing.*;

public class ListDemo extends JFrame {

    private JList<String> list;
    private String[] colour = {"Red", "Green", "Blue", "Yellow", "Orange", "Purple", "Cyan", "Magenta", "Black", "White"};
    private JScrollPane scrl;

    public ListDemo() {
        super("List Demo");

        // Create the JList and set selection mode
        list = new JList<>(colour);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Make sure a few rows are visible and wrap it in a scroll pane
        list.setVisibleRowCount(3);
        scrl = new JScrollPane(list);

        // Add the scroll pane to the frame
        add(scrl);

        // Basic frame setup
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(200, 150);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create an instance of ListDemo
        new ListDemo();
    }
}
