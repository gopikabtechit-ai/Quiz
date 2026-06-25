import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizDesign extends JFrame implements ActionListener {

    JLabel title, question;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton next;

    int index = 0;
    int score = 0;

    String[] questions = {
            "Java is a ?",
            "Which keyword creates object?",
            "Entry point of Java program?"
    };

    String[][] options = {
            {"Language", "OS", "Browser", "DB"},
            {"new", "class", "this", "create"},
            {"main()", "run()", "start()", "init()"}
    };

    int[] answers = {0, 0, 0};

    public QuizDesign() {

        setTitle("Quiz Application");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background panel
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 700, 500);
        panel.setBackground(new Color(44, 62, 80));
        panel.setLayout(null);
        add(panel);

        // Title
        title = new JLabel("QUIZ");
        title.setBounds(280, 20, 200, 40);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.YELLOW);
        panel.add(title);

        // Question
        question = new JLabel();
        question.setBounds(50, 90, 600, 30);
        question.setFont(new Font("Arial", Font.BOLD, 18));
        question.setForeground(Color.WHITE);
        panel.add(question);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        JRadioButton[] opts = {opt1, opt2, opt3, opt4};
        int y = 140;

        for (JRadioButton opt : opts) {
            opt.setBounds(70, y, 300, 30);
            opt.setBackground(new Color(44, 62, 80));
            opt.setForeground(Color.WHITE);
            opt.setFont(new Font("Arial", Font.PLAIN, 16));
            panel.add(opt);
            y += 40;
        }

        bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);

        next = new JButton("NEXT");
        next.setBounds(280, 350, 120, 35);
        next.setFont(new Font("Arial", Font.BOLD, 14));
        next.addActionListener(this);
        panel.add(next);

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

        if (selected == answers[index]) score++;

        index++;

        if (index < questions.length) {
            loadQuestion();
        } else {
            showThankYouScreen();
        }
    }

    void showThankYouScreen() {

        getContentPane().removeAll();
        repaint();

        JPanel endPanel = new JPanel();
        endPanel.setBackground(new Color(39, 174, 96));
        endPanel.setLayout(null);
        add(endPanel);

        JLabel thank = new JLabel("THANK YOU!!");
        thank.setBounds(200, 120, 400, 50);
        thank.setFont(new Font("Arial", Font.BOLD, 36));
        thank.setForeground(Color.WHITE);
        endPanel.add(thank);

        JLabel quote = new JLabel("<html><center>\"Learning never exhausts the mind.\"<br>- Leonardo da Vinci</center></html>");
        quote.setBounds(150, 200, 400, 60);
        quote.setFont(new Font("Arial", Font.ITALIC, 16));
        quote.setForeground(Color.WHITE);
        endPanel.add(quote);

        JLabel result = new JLabel("Your Score: " + score);
        result.setBounds(270, 300, 200, 30);
        result.setFont(new Font("Arial", Font.BOLD, 18));
        result.setForeground(Color.WHITE);
        endPanel.add(result);

        setVisible(true);
    }

    public static void main(String[] args) {
        new QuizDesign();
    }
}
