package oosdlab6;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DinnerMenu {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Mnemonics");

        // --- face Menu ---
        JMenu face = new JMenu("face");
        face.setMnemonic(KeyEvent.VK_U);
        face.add(new JMenuItem("chin"));
        face.add(new JMenuItem("nose"));
        face.add(new JMenuItem("eyes"));

       

        // Quit item with accelerator and listener
        JMenuItem quitItem = new JMenuItem("Quit");
        quitItem.setMnemonic(KeyEvent.VK_Q);
        quitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, Event.CTRL_MASK));
        quitItem.addActionListener(e -> System.exit(0));
        face.add(quitItem);

        // --- Spices Menu ---
        JMenu body = new JMenu("body");
        body.setMnemonic(KeyEvent.VK_S);

        JCheckBoxMenuItem thyme = new JCheckBoxMenuItem("hair");
        thyme.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                System.out.println("hair added!");
            } else {
                System.out.println("hair removed!");
            }
        });
        body.add(thyme);

        body.add(new JCheckBoxMenuItem("hands"));
        body.add(new JCheckBoxMenuItem("tummy", true));
        body.add(new JCheckBoxMenuItem("legs"));

       

        // --- Menu Bar ---
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(face);
        menuBar.add(body);
       

        frame.setJMenuBar(menuBar);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setVisible(true);
    }
}

