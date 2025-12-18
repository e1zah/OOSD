import java.awt.*;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Counter extends JFrame implements ActionListener{

	JPanel pnl1, pnl2;
	JButton btn;
	JLabel lbl;
	JTextField countertxtbx;
	int count;
	
	public Counter() {
		// TODO Auto-generated constructor stub
		super("counter");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



		
		btn = new JButton ("count");
		lbl = new JLabel ("counter");
		countertxtbx = new JTextField("value is 0");
		
		pnl1 = new JPanel();
		pnl2 = new JPanel();
		
		pnl1.add(lbl);
		pnl1.add(btn);
		
		pnl1.setBorder(new BevelBorder(BevelBorder.LOWERED));
		pnl2.setBorder(new TitledBorder("Input Details"));
		
		pnl1.add(lbl);
		pnl1.add(btn);
		
		pnl2.add(countertxtbx);
		
		btn.addActionListener(this);
		
		
		this.setLayout(new GridLayout(2,1));
		
		this.add(pnl1);
		this.add(pnl2);
		
		
		
		
		
		
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Counter win = new Counter();
		win.setVisible(true);
	}

	public void actionPerformed(ActionEvent e)
	{
		count++;
		countertxtbx.setText("value is " + String.valueOf(count));
	}
}
