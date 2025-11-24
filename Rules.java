package quiz.application;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import quiz.application.Login;

public class Rules extends JFrame implements ActionListener {
    String name;
    JButton b, bb;

    Rules(String name) {
        this.name = name;

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(800, 650);
        setLocation(300, 150);
        setVisible(true);

        JLabel n = new JLabel("Welcome " + name);
        n.setBounds(50, 20, 600, 30);
        n.setFont(new Font("Mongolian Baiti", Font.ITALIC, 28));
        n.setForeground(Color.MAGENTA);
        add(n);

        JLabel r = new JLabel();
        r.setBounds(20, 90, 700, 350);
        r.setFont(new Font("Mongolian Baiti", Font.ITALIC, 15));
        r.setForeground(Color.RED);
        r.setText(
                "<html>" +
                        "1. You are trained to be a programmer and not a story teller, answer point to point<br><br>" +
                        "2. Do not unnecessarily smile at the person sitting next to you, they may also not know the answer<br><br>" +
                        "3. You may have lot of options in life but here all the questions are compulsory<br><br>" +
                        "4. Crying is allowed but please do so quietly.<br><br>" +
                        "5. Only a fool asks and a wise answers (Be wise, not otherwise)<br><br>" +
                        "6. Do not get nervous if your friend is answering more questions, may be he/she is doing Jai Mata Di<br><br>" +
                        "7. Brace yourself, this paper is not for the faint hearted<br><br>" +
                        "8. May you know more than what John Snow knows, Good Luck<br><br>" +
                        "</html>");
        add(r);

        bb = new JButton("BACK");
        bb.setBounds(20, 500, 120, 25);
        bb.setBackground(Color.PINK);
        bb.addActionListener(this);
        add(bb);

        b = new JButton("START");
        b.setBounds(650, 500, 120, 25);
        b.setBackground(Color.PINK);
        b.addActionListener(this);
        add(b);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b) {
            setVisible(false);
            new my_quiz(name);
        } else if (ae.getSource() == bb) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new my_quiz("User");
    }
}
