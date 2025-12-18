import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TextDemo extends JFrame implements ActionListener {

	protected JTextField textField;
	protected JTextArea textArea;
	public static final String newline = "\n";

	public TextDemo() {
		super("text demo");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// create textField
		textField = new JTextField(20);
		textField.addActionListener(this);

		// set rows and columns
		textArea = new JTextArea(5, 20);
		textArea.setEditable(false);

		// add scroll pane
		JScrollPane scrollPane = new JScrollPane(textArea);

		// add components to frame
		this.add(textField, BorderLayout.NORTH);
		this.add(scrollPane, BorderLayout.SOUTH);
	}

	public void actionPerformed(ActionEvent e) {
		String text = textField.getText();
		textArea.append(text + newline);
		textField.selectAll();

	}

	public static void main(String[] args) {
		TextDemo frame = new TextDemo();
		frame.pack();
		frame.setVisible(true);
	}

}
