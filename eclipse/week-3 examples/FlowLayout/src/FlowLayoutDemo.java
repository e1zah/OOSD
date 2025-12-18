import javax.swing.*;
public class FlowLayoutDemo extends JFrame {
	
	JPanel layoutPanel;
	JLabel lbl;
	JButton btn;
	JTextField txtbx;

	public FlowLayoutDemo() {
		super("Flow layout demo");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		layoutPanel = new JPanel();
		
		//create components 
		btn = new JButton("swing");
		lbl = new JLabel("hello world");
		txtbx = new JTextField("text box");
		
		//add components 
		layoutPanel.add(btn);
		layoutPanel.add(lbl);
		layoutPanel.add(txtbx);
		layoutPanel.setBorder(BorderFactory.createEmptyBorder(30,30,10,30));
		getContentPane().add(layoutPanel);
		
	}

	public static void main(String[] args) {
		FlowLayoutDemo demo = new FlowLayoutDemo();
		demo.pack();
		demo.setVisible(true);
		

		

	}

}
