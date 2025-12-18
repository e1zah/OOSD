
//file: PictureButton.java
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PictureButton extends JFrame {
public PictureButton() {
super("PictureButton v1.0");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setSize(200, 200);
setLocation(200, 200);
// Image should be placed in the main project directory
// Otherwise the path relative to project directory should be given (e.g.,

Icon icon = new ImageIcon("images/rhino.gif");
JButton button = new JButton(icon);

button.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent ae) {
System.out.println("Urp!");
}
});
Container content = getContentPane();
content.setLayout(new FlowLayout( ));
content.add(button);
setVisible(true);
}

public static void main(String[] args) {
new PictureButton();
}
}