/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;
import javax.swing.*;
import java.util.ArrayList;

/**
 *
 * @author root
 */

class Address {
    String name;
    String homePhone;
    String mobile;
}

public class Q2 {

    static ArrayList<Address> list = new ArrayList<>();

    public static void main(String[] args) {

        JFrame f = new JFrame("Address Book");
        JButton add = new JButton("Add");
        JButton view = new JButton("View");

        add.setBounds(50, 50, 100, 30);
        view.setBounds(50, 100, 100, 30);

        add.addActionListener(e -> {
            Address a = new Address();
            a.name = JOptionPane.showInputDialog("Enter Name");
            a.mobile = JOptionPane.showInputDialog("Enter Mobile");
            list.add(a);
        });

        view.addActionListener(e -> {
            String msg = "";
            for (Address a : list)
                msg += a.name + " - " + a.mobile + "\n";
            JOptionPane.showMessageDialog(f, msg);
        });

        f.add(add);
        f.add(view);
        f.setSize(250, 250);
        f.setLayout(null);
        f.setVisible(true);
    }
}
