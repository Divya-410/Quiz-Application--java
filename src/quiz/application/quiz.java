package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class quiz extends JFrame implements ActionListener {

    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];

    JLabel qno, que;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup grp;

    JButton next, submit, lifeline;

    public static int timer = 15;
    public static int count = 0;
    public static int score = 0;
    public static int ans_given = 0;

    String name;

    quiz(String name) {

        this.name = name;

        setBounds(100, 50, 1200, 800);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/quiz.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1200, 300);
        add(image);
        
        qno = new JLabel();
        qno.setBounds(100, 350, 50, 30);
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(qno);

        que = new JLabel();
        que.setBounds(150, 350, 900, 30);
        que.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(que);

        // Questions
        questions[0][0] = "Which is used to find and fix bugs in Java programs?";
        questions[0][1] = "JVM";
        questions[0][2] = "JDB";
        questions[0][3] = "JDK";
        questions[0][4] = "JRE";

        questions[1][0] = "Return type of hashCode() method?";
        questions[1][1] = "int";
        questions[1][2] = "Object";
        questions[1][3] = "long";
        questions[1][4] = "void";

        questions[2][0] = "Random class belongs to which package?";
        questions[2][1] = "java.util";
        questions[2][2] = "java.lang";
        questions[2][3] = "java.awt";
        questions[2][4] = "java.io";

        questions[3][0] = "Interface with no methods is called?";
        questions[3][1] = "Runnable";
        questions[3][2] = "Abstract";
        questions[3][3] = "Marker Interface";
        questions[3][4] = "CharSequence";

        questions[4][0] = "String created using new keyword stored in?";
        questions[4][1] = "Stack";
        questions[4][2] = "Heap";
        questions[4][3] = "ROM";
        questions[4][4] = "Cache";

        questions[5][0] = "Which is marker interface?";
        questions[5][1] = "Runnable";
        questions[5][2] = "Remote";
        questions[5][3] = "Readable";
        questions[5][4] = "Result";

        questions[6][0] = "Keyword used to access package?";
        questions[6][1] = "import";
        questions[6][2] = "package";
        questions[6][3] = "extends";
        questions[6][4] = "export";

        questions[7][0] = "JAR stands for?";
        questions[7][1] = "Java Archive";
        questions[7][2] = "Java App Runner";
        questions[7][3] = "Java Resource";
        questions[7][4] = "Java Runner";

        questions[8][0] = "Mutable class in Java?";
        questions[8][1] = "StringBuilder";
        questions[8][2] = "String";
        questions[8][3] = "Integer";
        questions[8][4] = "Byte";

        questions[9][0] = "Portability and security achieved by?";
        questions[9][1] = "Bytecode executed by JVM";
        questions[9][2] = "Applet";
        questions[9][3] = "Exception handling";
        questions[9][4] = "Dynamic binding";

        // Correct Answers
        answers[0][1] = "JDB";
        answers[1][1] = "int";
        answers[2][1] = "java.util";
        answers[3][1] = "Marker Interface";
        answers[4][1] = "Heap";
        answers[5][1] = "Remote";
        answers[6][1] = "import";
        answers[7][1] = "Java Archive";
        answers[8][1] = "StringBuilder";
        answers[9][1] = "Bytecode executed by JVM";

        opt1 = new JRadioButton();
        opt1.setBounds(170, 420, 700, 30);
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(170, 460, 700, 30);
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(170, 500, 700, 30);
        add(opt3);

        opt4 = new JRadioButton();
        opt4.setBounds(170, 540, 700, 30);
        add(opt4);

        grp = new ButtonGroup();
        grp.add(opt1);
        grp.add(opt2);
        grp.add(opt3);
        grp.add(opt4);

        next = new JButton("Next");
        next.setBounds(950, 450, 200, 40);
        next.addActionListener(this);
        add(next);

        submit = new JButton("Submit");
        submit.setBounds(950, 510, 200, 40);
        submit.setEnabled(false);
        submit.addActionListener(this);
        add(submit);

        lifeline = new JButton("50-50 Lifeline");
        lifeline.setBounds(950, 570, 200, 40);
        lifeline.addActionListener(this);
        add(lifeline);

        start(count);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);

        String time = "Time left: " + timer + " seconds";
        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma", Font.BOLD, 20));
        g.drawString(time, 900, 400);

        timer--;

        try {
            Thread.sleep(1000);
            repaint();
        } catch (Exception e) {}

        if (timer < 0) {

            timer = 15;

            if (grp.getSelection() == null) {
                useranswers[count][0] = "";
            } else {
                useranswers[count][0] = grp.getSelection().getActionCommand();
            }

            count++;

            if (count == 9) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }

            if (count < 10) {
                start(count);
            } else {
                calculateScore();
            }
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == next) {

            if (grp.getSelection() == null) {
                useranswers[count][0] = "";
            } else {
                useranswers[count][0] = grp.getSelection().getActionCommand();
            }

            count++;
            timer = 15;

            if (count == 9) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }

            start(count);

        } else if (ae.getSource() == submit) {

            if (grp.getSelection() == null) {
                useranswers[count][0] = "";
            } else {
                useranswers[count][0] = grp.getSelection().getActionCommand();
            }

            calculateScore();

        } else if (ae.getSource() == lifeline) {

            opt2.setEnabled(false);
            opt3.setEnabled(false);
            lifeline.setEnabled(false);
        }
    }

    public void calculateScore() {

        for (int i = 0; i < 10; i++) {
            if (useranswers[i][0].equals(answers[i][1])) {
                score += 10;
            }
        }

        JOptionPane.showMessageDialog(this, "Your Score is: " + score);
        System.exit(0);
    }

    public void start(int count) {

        qno.setText((count + 1) + ".");
        que.setText(questions[count][0]);

        opt1.setText(questions[count][1]);
        opt1.setActionCommand(questions[count][1]);

        opt2.setText(questions[count][2]);
        opt2.setActionCommand(questions[count][2]);

        opt3.setText(questions[count][3]);
        opt3.setActionCommand(questions[count][3]);

        opt4.setText(questions[count][4]);
        opt4.setActionCommand(questions[count][4]);

        grp.clearSelection();
    }

    public static void main(String[] args) {
        new quiz("User");
    }
}