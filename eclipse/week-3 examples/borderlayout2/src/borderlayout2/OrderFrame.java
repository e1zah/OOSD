package borderlayout2;

import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.TitledBorder;

public class OrderFrame extends JFrame {
	JPanel panelheader, panelline, panelbutton;

	public OrderFrame() {
		super("Order information");
		this.setSize(400, 300);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		panelheader = new JPanel();
		panelheader.setBorder(new TitledBorder("Order Header"));
		panelline = new JPanel();
		panelline.setBorder(new TitledBorder("Order Line "));
		panelbutton = new JPanel();
		panelbutton.setBorder(new BevelBorder(BevelBorder.RAISED));
		this.add(panelheader, BorderLayout.NORTH);
		this.add(panelline, BorderLayout.CENTER);
		this.add(panelbutton, BorderLayout.SOUTH);
		JLabel label = new JLabel("Order Number :");
		JTextField number = new JTextField(20); // 20 characters
		panelheader.add(label);
		panelheader.add(number);
		JButton addbtn = new JButton("Add order");
		JButton removebtn = new JButton("Remove order");
		panelbutton.add(addbtn);
		panelbutton.add(removebtn);
		this.setVisible(true);
	}

public static void main(String[] args) {
// TODO Auto-generated method stub
OrderFrame frame = new OrderFrame();

}
}
