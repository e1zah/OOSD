
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankAccountDemo extends JFrame implements ActionListener {
	JLabel label1, label2, label3;
	JTextField tfName, tfAdd, tfPhone;
	JRadioButton option1, option2;
	JButton btn;
	JCheckBox cb1, cb2;

	JTextArea textarea;
	JPanel pnl1, pnl2, pnl3;
	ButtonGroup group;

	public BankAccountDemo() 
    {
    	super("Bank Account");
    	this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    	
    	label1 = new JLabel("Name");
    	label2 = new JLabel("Address");
    	label3 = new JLabel("phone number");
    	
    	tfName = new JTextField(15);
    	tfAdd = new JTextField(15);
    	tfPhone = new JTextField(15);
    	
    	cb1 = new JCheckBox("email");
    	cb2 = new JCheckBox("SMS");
    	
    	option1 = new JRadioButton("saving account");
    	option1.setActionCommand("saving account");
    	
    	option2 = new JRadioButton("nomral account");
    	option2.setActionCommand("normal account");
    	
    	group = new ButtonGroup();
    	group.add(option1);
    	group.add(option2);
    	
    	btn = new JButton("submit");
    	
    	btn.addActionListener(this);
    	
    	pnl1 = new JPanel();
    	pnl2 = new JPanel();
    	
    	pnl1.add(label1);
    	pnl1.add(tfAdd);
    	
    	pnl1.add(label2);
    	pnl1.add(tfPhone);
    	
    	pnl2.add(cb1);
    	pnl2.add(cb2);
    	pnl2.add(option1);
    	pnl2.add(option2);
    	pnl2.add(btn);
    	
    	textarea = new JTextArea(10, 40);
    	
    	JScrollPane scrollpane = new JScrollPane(textarea);
    	
    	this.add(pnl1, BorderLayout.NORTH);
    	this.add(pnl2, BorderLayout.CENTER);
    	this.add(scrollpane, BorderLayout.SOUTH);
    	this.pack();
    	this.setVisible(true);
    }
    	
    	public static void main (String [] args)
    	{
    		BankAccountDemo win = new BankAccountDemo();
    	}
    	
    	public void actionPerformed(ActionEvent e)
    	{
    		if(e.getActionCommand().equals("submit")) {
    			String bankaccountobj = tfName.getText() + ", " +tfAdd.getText() + ", " + tfPhone.getText();
    		
	    		if(cb1.isSelected())
	    		{
	    			bankaccountobj = bankaccountobj + ", " + cb2.getActionCommand();
	    		}
	    		
	    		if(cb2.isSelected())
	    		{
	    			bankaccountobj = bankaccountobj + ", " + cb2.getActionCommand();
	    		}
	    		textarea.append(bankaccountobj+ ", " + group.getSelection().getActionCommand());
	    			
    		}
    	}
    }
