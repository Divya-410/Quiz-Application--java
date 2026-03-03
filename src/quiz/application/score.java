package quiz.application;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class score extends JFrame implements ActionListener {
    
    score(String name, int score){
        
        setBounds(200, 80, 1000, 700);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/score.png"));
        Image i2 = i1.getImage().getScaledInstance(300,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1200, 300);
        add(image);
        
        JLabel heading = new JLabel("Thank You " + name );
        heading.setBounds(300, 300, 400, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 30));
        heading.setForeground(new Color(30, 144, 255));
        add(heading);
        
        JLabel marks = new JLabel("Your Score is " + score);
        marks.setBounds(350, 370, 300, 40);
        marks.setFont(new Font("Tahoma", Font.PLAIN, 26));
        add(marks);
        
        JButton submit = new JButton("Play again");
        submit.setBounds(400, 450, 200, 45);
        submit.setFont(new Font("Tahoma", Font.PLAIN, 22));
       submit.setBackground(new Color(30,144,255));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);
        
        setVisible(true);
    } 
    
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new login();
    }     
    
    public static void main(String[] args){
        new score("User", 0);
    }
}