package Quizapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class QuizUI extends JFrame implements ActionListener {
    private List<Questions> questions;
    private int currentIndex = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JRadioButton[] optionButtons = new JRadioButton[4];
    private ButtonGroup group;
    private JButton nextButton;

    public QuizUI(List<Questions> questions) {
        this.questions = questions;
        setTitle("Smart Quiz App");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel panel = new JPanel(new GridLayout(5, 1));
        group = new ButtonGroup();

        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i] = new JRadioButton();
            group.add(optionButtons[i]);
            panel.add(optionButtons[i]);
        }

        nextButton = new JButton("Next");
        nextButton.addActionListener(this);
        panel.add(nextButton);

        add(questionLabel, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        displayQuestion();
    }

    private void displayQuestion() {
        if (currentIndex < questions.size()) {
            Questions q = questions.get(currentIndex);
            questionLabel.setText("Q" + (currentIndex + 1) + ": " + q.getText());
            List<String> options = q.getOptions();

            for (int i = 0; i < optionButtons.length; i++) {
                optionButtons[i].setText(options.get(i));
                optionButtons[i].setSelected(false);
            }
        } else {
            showResult();
        }
    }

    private void showResult() {
        JOptionPane.showMessageDialog(this,
                "Your score: " + score + " / " + questions.size(),
                "Quiz Finished", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int selected = -1;
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) selected = i;
        }

        if (selected == questions.get(currentIndex).getCorrectIndex()) score++;
        currentIndex++;
        displayQuestion();
    }
}
