import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApplication extends JFrame implements ActionListener {

    // Questions, options, answers
    String[] questions = {
            "1. What is Java?",
            "2. Which keyword is used to inherit a class?",
            "3. Which method is the entry point of Java program?",
            "4. Which company developed Java?",
            "5. Which package is used for GUI?"
    };

    String[][] options = {
            {"Programming Language", "Operating System", "Browser", "Database"},
            {"this", "super", "extends", "implements"},
            {"start()", "main()", "run()", "init()"},
            {"Google", "Microsoft", "Sun Microsystems", "Apple"},
            {"java.util", "java.sql", "java.swing", "java.awt"}
    };

    int[] answers = {0, 2, 1, 2, 3};

    int index = 0;
    int score = 0;

    JLabel question;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton next;

    public QuizApplication() {
        setTitle("Quiz Application");
        setSize(600, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        question = new JLabel();
        question.setBounds(50, 30, 500, 30);
        question.setFont(new Font("Arial", Font.BOLD, 16));
        add(question);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        opt1.setBounds(50, 80, 300, 30);
        opt2.setBounds(50, 120, 300, 30);
        opt3.setBounds(50, 160, 300, 30);
        opt4.setBounds(50, 200, 300, 30);

        bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);

        add(opt1);
        add(opt2);
        add(opt3);
        add(opt4);

        next = new JButton("Next");
        next.setBounds(200, 260, 120, 30);
        next.addActionListener(this);
        add(next);

        loadQuestion();
        setVisible(true);
    }

    void loadQuestion() {
        bg.clearSelection();
        question.setText(questions[index]);
        opt1.setText(options[index][0]);
        opt2.setText(options[index][1]);
        opt3.setText(options[index][2]);
        opt4.setText(options[index][3]);
    }

    public void actionPerformed(ActionEvent e) {

        int selected = -1;
        if (opt1.isSelected()) selected = 0;
        if (opt2.isSelected()) selected = 1;
        if (opt3.isSelected()) selected = 2;
        if (opt4.isSelected()) selected = 3;

        if (selected == answers[index]) {
            score++;
        }

        index++;

        if (index < questions.length) {
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Quiz Completed!\nYour Score: " + score + "/" + questions.length);
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new QuizApplication();
    }
}
