package Quizapp;

import java.util.List;
import javax.swing.SwingUtilities;

public class QuizApp {
    public static void main(String[] args) {
        List<Questions> questions = QuestionLoader.load("data/questions.json");
        SwingUtilities.invokeLater(() -> new QuizUI(questions).setVisible(true));
    }
}

