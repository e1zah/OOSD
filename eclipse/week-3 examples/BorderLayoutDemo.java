import java.awt.BorderLayout;
import javax.swing.*;

public class BorderLayoutDemo extends JFrame {

	JPanel layoutPanel;
	JButton btn;
	JLabel lbl;
	JTextField txtbx;

	public BorderLayoutDemo() {
		super("Border layout demo");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		layoutPanel = new JPanel(new BorderLayout());

//create components
		btn = new JButton("swing button");
		lbl = new JLabel("hello world");
		txtbx = new JTextField("text box");

		// add components to JPanel
		layoutPanel.add(lbl, BorderLayout.WEST);
		layoutPanel.add(txtbx, BorderLayout.EAST);
		layoutPanel.add(btn, BorderLayout.SOUTH);
		layoutPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
		getContentPane().add(layoutPanel);
	}

	public static void main(String[] args) {
		BorderLayoutDemo demo = new BorderLayoutDemo();
		demo.pack();
		demo.setVisible(true);
	}

}
