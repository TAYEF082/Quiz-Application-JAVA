package quiz.application;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import quiz.application.java.Rules;

public class Login extends JFrame implements ActionListener{
    JButton b, bb;
    JTextField tfname;

    Login() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.jpeg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 600, 500);
        add(image);

        JLabel heading = new JLabel("QUIZ_GAME");
        heading.setBounds(750, 60, 300, 45);
        heading.setFont(new Font("Viner Hand ITC", Font.ITALIC, 25));
        heading.setForeground(Color.RED);
        add(heading);

        JLabel name = new JLabel("ENTER YOUR NAME");
        name.setBounds(735, 150, 300, 20);
        name.setFont(new Font("Mongolian Baiti", Font.ITALIC, 25));
        name.setForeground(Color.BLUE);
        add(name);

        tfname = new JTextField();
        tfname.setBounds(735, 200, 300, 25);
        tfname.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        add(tfname);

        b = new JButton("Rules");
        b.setBounds(735, 270, 120, 25);
        b.setBackground(Color.PINK);
        b.addActionListener(this);
        add(b);

        bb = new JButton("BACK");
        bb.setBounds(915, 270, 120, 25);
        bb.setBackground(Color.PINK);
        bb.addActionListener(this);
        add(bb);

        setSize(1200, 500);
        setLocation(200, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b) {
            String name = tfname.getText();
            setVisible(false);
            new Rules(name);
        } else if (ae.getSource() == bb) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
