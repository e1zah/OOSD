import java.awt.GridLayout;
import javax.swing.*;

public class GridLayoutDemo extends JFrame {

	JPanel layoutPanel;
	JButton btn;
	JLabel lbl;
	JTextField txtbx;
	
	public GridLayoutDemo() {
		super("layout demo");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		GridLayout grid = new GridLayout(3,1);
		layoutPanel = new JPanel(grid);
		
		//create components 
		btn = new JButton ("hello i am swing button");
		lbl = new JLabel("hello world");
		txtbx = new JTextField("text");
		
		//add components to JPanel
		layoutPanel.add(btn);
		layoutPanel.add(lbl);
		layoutPanel.add(txtbx);
		
		//create empty border at top, right, bottom, left
		layoutPanel.setBorder(BorderFactory.createEmptyBorder(30,30,10,30));
		getContentPane().add(layoutPanel);
		
		
	}

	public static void main(String[] args) {
		GridLayoutDemo demo = new GridLayoutDemo();
		demo.pack();
		demo.setVisible(true);
		

	}

}
