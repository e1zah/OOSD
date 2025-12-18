import java.awt.BorderLayout;
import java.awt.event.*;
import javax.swing.*;

public class DemoButtonClick extends JFrame implements ActionListener {
	JButton button;
	JLabel textLabel;

	public DemoButtonClick() {
		super("The Frame");
		setSize(300, 300);
		setLocation(100, 100);
		
//Create Components
		button = new JButton("Click Button");
		textLabel = new JLabel("Welcome to Swing Tutorial");
		this.add(textLabel, BorderLayout.CENTER);
		this.add(button, BorderLayout.SOUTH);
		
//(Add Action Listener
		button.addActionListener(this);
	}
	
	public void actionPerformed(ActionEvent e) {
		textLabel.setText("Hello there");
	}

	public static void main(String[] args) {
//Create frame object and make visble
		DemoButtonClick frame = new DemoButtonClick();
		frame.pack();
		frame.setVisible(true);
	}
}