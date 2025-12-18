import java.awt.BorderLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.util.Date;
public class clientManagement extends JFrame {
	
	JPanel clientTab, accountTab, statisticTab;
	
	ArrayList<Client> clientList = new ArrayList<Client>();
	ArrayList<Account> accountList = new ArrayList<Account>();
	int currentClient =-1;
	
	JPanel tablePanel;
	JTextArea txtArea;
	JTextField nametf;
	JTextField  numbertf;
	JTextField accountNotf, balancetf;
	JRadioButton savingRb, normalRb;
	JLabel lbTotalBalance;
	 private JTable table;
	 private DefaultTableModel tableModel;

	
	public clientManagement()
	{
		super("Client Management");
		
		createMenu();
		
		clientTab = new JPanel();
		accountTab = new JPanel();
		statisticTab = new JPanel();
		JTabbedPane tabs = new JTabbedPane();
		
		tabs.add(clientTab, "Client Information");
		tabs.add(accountTab, "Account Information");
		tabs.add(statisticTab, "Statistic");
		
		this.add(tabs);
		Client_GUI();
		Account_GUI();
		Statistic_GUI();
		
	}
	
	public void Client_GUI() {
	    clientTab.setLayout(new BorderLayout());
	    JLabel lb1 = new JLabel("Client Name:");
	    JLabel lb2 = new JLabel("Phone Number");

	    nametf = new JTextField(20);
	    numbertf = new JTextField(15);

	    JButton addBtn = new JButton("Add");
	    JButton updateBtn = new JButton("Update");
	    JButton nextBtn = new JButton("Next");

	    JPanel addPn = new JPanel();
	    JPanel btnPn = new JPanel();
	    addPn.add(lb1);
	    addPn.add(nametf);
	    addPn.add(lb2);
	    addPn.add(numbertf);
	    addPn.add(addBtn);
	    addPn.add(updateBtn);
	    addPn.add(nextBtn);

	    // Create table
	    String[] columnsName = {"Name: ", "Phone Number: "};
	    tableModel = new DefaultTableModel(columnsName, 0);
	    table = new JTable(tableModel);
	    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	    table.setAutoCreateRowSorter(true);

	    // Add table to tablePanel and add to clientTab
	    tablePanel = new JPanel(new BorderLayout());
	    tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);
	    clientTab.add(tablePanel, BorderLayout.CENTER);  

	    clientTab.add(addPn, BorderLayout.NORTH);
	    clientTab.add(btnPn, BorderLayout.SOUTH);

	    // Table selection listener
	    table.getSelectionModel().addListSelectionListener(e -> {
	        int selectedRow = table.getSelectedRow();
	        if (selectedRow == -1) {
	            nametf.setText("");
	            numbertf.setText("");
	            currentClient = -1;
	        } else {
	            nametf.setText((String) tableModel.getValueAt(selectedRow, 0));
	            numbertf.setText((String) tableModel.getValueAt(selectedRow, 1));
	            currentClient = selectedRow;
	            showDetailClient_Accounts();
	            showStatistic();
	        }
	    });

	    // Add button
	    addBtn.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            Client client = new Client(nametf.getText(), numbertf.getText());
	            clientList.add(client);
	            updateTable();  // refresh table
	            currentClient = clientList.size() - 1; // select new client
	            table.setRowSelectionInterval(currentClient, currentClient);
	            showDetailClient_Accounts();
	            showStatistic();
	        }
	    });

	    // Next button
	    nextBtn.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            if (clientList.size() == 0) return;

	            if (currentClient == clientList.size() - 1)
	                currentClient = 0;
	            else
	                currentClient++;

	            table.setRowSelectionInterval(currentClient, currentClient);
	            showDetailClient_Accounts();
	            showStatistic();
	        }
	    });
	}

	// Must be outside Client_GUI()
	private void updateTable() {
	    tableModel.setRowCount(0); // Clear table
	    for (Client c : clientList) {
	        tableModel.addRow(new Object[] { c.getName(), c.getNumber() });
	    }
	}

	  public void createMenu() {
	        JMenuBar menuBar = new JMenuBar();

	        // FILE MENU
	        JMenu fileMenu = new JMenu("File");
	        JMenuItem exitItem = new JMenuItem("Exit");
	        exitItem.addActionListener(e -> System.exit(0));
	        fileMenu.add(exitItem);

	        // HELP MENU
	        JMenu helpMenu = new JMenu("Help");
	        JMenuItem aboutItem = new JMenuItem("About");
	        aboutItem.addActionListener(e -> {
	            JOptionPane.showMessageDialog(this,
	                    "Client Management System",
	                    "About",
	                    JOptionPane.INFORMATION_MESSAGE);
	        });
	        helpMenu.add(aboutItem);

	        // Add menus to menu bar
	        menuBar.add(fileMenu);
	        menuBar.add(helpMenu);

	        // Attach menu bar to JFrame
	        this.setJMenuBar(menuBar);
	    }
	
	public void Account_GUI()
	{
		JPanel addPn = new JPanel();
		JPanel displayPn = new JPanel();
		
		JLabel lb1 = new JLabel ("Account number");
		accountNotf = new JTextField(15);
		JLabel lb2 = new JLabel("Balance");
		balancetf= new JTextField(20);
		savingRb = new JRadioButton("Saving Account");
		normalRb = new JRadioButton("Normal Account");
		normalRb.setSelected(true);
		
		ButtonGroup group = new ButtonGroup();
		group.add(normalRb);
		group.add(savingRb);
		JButton addBtn = new JButton("Add");
		txtArea = new JTextArea(10,20);
		
		addPn.add(lb1);
		addPn.add(accountNotf);
		addPn.add(lb2);
		addPn.add(balancetf);
		addPn.add(savingRb);
		addPn.add(normalRb);
		addPn.add(addBtn);
		
		addBtn.addActionListener(new ActionListener()
				{
			public void actionPerformed(ActionEvent e) 
			{
				String accountNo = accountNotf.getText();
				if(accountNo.isEmpty()==false)
					try {
						Double balance = Double.parseDouble(balancetf.getText());
						Boolean saving = false;
						if(savingRb.isSelected())
							saving = true;
						Account account = new Account( accountNo, balance, saving);
						accountList.add(account);
						txtArea.append(account.toString());
						
						if(currentClient != -1)
						{
							clientList.get(currentClient).addAccount(account);
							accountNotf.setText("");
							balancetf.setText("");
							
						}
						showStatistic();
					}catch (Exception exception) {
						System.out.println("Invalid input");
					}
			}
				});
		
	displayPn.add(new JScrollPane(txtArea));
	
	accountTab.setLayout(new BorderLayout());
	accountTab.add(addPn, BorderLayout.NORTH);
	accountTab.add(displayPn, BorderLayout.CENTER);
	
	}
	
	public void Statistic_GUI() {
	    lbTotalBalance = new JLabel("Total balance of all accounts of the user name is 0");
	    statisticTab.add(lbTotalBalance);

	    // Show today's date in console (optional)
	    Date today = new Date(); // java.util.Date
	    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
	    System.out.println("Today's date: " + df.format(today));
	}

	
	public void showDetailClient_Accounts()
	{
	    if (currentClient != -1)
	    {
	        nametf.setText(clientList.get(currentClient).getName());
	        numbertf.setText(String.valueOf(clientList.get(currentClient).getNumber()));

	        txtArea.setText(clientList.get(currentClient).getAccountsString());
	        accountNotf.setText("");
	        balancetf.setText("");
	    }
	}

	public void showStatistic() {
	    if (currentClient != -1 && !nametf.getText().isEmpty()) {
	        double totalbalance = clientList.get(currentClient).getTotalBalance();

	        Date today = new Date();  // java.util.Date
	        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

	        lbTotalBalance.setText("Total balance of all accounts of " 
	                               + nametf.getText() 
	                               + " is " + totalbalance
	                               + " | Date: " + df.format(today));
	    }
	}



	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		clientManagement win = new clientManagement();
		win.setVisible(true);
		win.pack();

	}


}
