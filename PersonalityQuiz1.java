
/*
 * Project: Personality Quiz Application
 * Course: INFO C 211 - Programming II
 * Author: Ana Gonzalez Hiraldo
 * Date: December 4, 2026
 * Description: Runs a personality quiz that predicts whether
 * the user is an introvert or an extrovert.
 */

package personalityquiz;

import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PersonalityQuiz {

    private ArrayList<QuizQuestion> questions;
    private int questionIndex;
    private int introvertScore;
    private int extrovertScore;

    private JFrame frame;
    private JLabel questionLabel;
    private JButton answerAButton;
    private JButton answerBButton;

    // Creates the personality quiz
    public PersonalityQuiz() {

        questions = new ArrayList<>();

        questionIndex = 0;
        introvertScore = 0;
        extrovertScore = 0;

        // Creates the quiz questions
        createQuestions();

        // Creates the quiz window
        createWindow();

        // Displays the first question
        displayQuestion();
    }

    // Adds the questions to the quiz
    private void createQuestions() {

        questions.add(new QuizQuestion(
                "How do you prefer to spend your free time?",
                "Reading a book or enjoying some quiet time.",
                "Going out with friends or meeting new people."
        ));

        questions.add(new QuizQuestion(
                "How do you feel at a large social gathering?",
                "I prefer smaller groups or familiar people.",
                "I enjoy meeting new people and socializing."
        ));

        questions.add(new QuizQuestion(
                "When you have a problem, what do you usually do?",
                "Think about it privately before discussing it.",
                "Talk to someone to share ideas and find a solution."
        ));

        questions.add(new QuizQuestion(
                "Which activity sounds more enjoyable?",
                "Spending a relaxing evening at home.",
                "Attending a party or going to an event."
        ));

        questions.add(new QuizQuestion(
                "How do you usually feel after a busy day?",
                "I need some quiet time to recharge.",
                "I feel energized by spending time with others."
        ));
    }

    // Creates the graphical interface
    private void createWindow() {

        frame = new JFrame("Personality Quiz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(20, 20));

        // Creates the title
        JLabel titleLabel = new JLabel(
                "Discover Your Personality!",
                JLabel.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        // Creates the question label
        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        // Creates the answer buttons
        answerAButton = new JButton();
        answerBButton = new JButton();

        answerAButton.setFont(new Font("Arial", Font.PLAIN, 14));
        answerBButton.setFont(new Font("Arial", Font.PLAIN, 14));

        answerAButton.setPreferredSize(new Dimension(250, 70));
        answerBButton.setPreferredSize(new Dimension(250, 70));

        // Adds an action listener to answer A
        answerAButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (questionIndex == questions.size()) {
                    restartQuiz();
                } else {
                    recordAnswer(true);
                }
            }
        });

        // Adds an action listener to answer B
        answerBButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                recordAnswer(false);
            }
        });

        // Organizes the answer buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 2, 15, 15));

        buttonPanel.add(answerAButton);
        buttonPanel.add(answerBButton);

        // Adds components to the window
        frame.add(titleLabel, BorderLayout.NORTH);
        frame.add(questionLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // Displays the current question and answer choices
    private void displayQuestion() {

        QuizQuestion currentQuestion = questions.get(questionIndex);

        questionLabel.setText(
                "<html><div style='text-align:center; width:450px;'>"
                + "Question " + (questionIndex + 1) + " of "
                + questions.size() + "<br><br>"
                + currentQuestion.getQuestion()
                + "</div></html>"
        );

        answerAButton.setText(
                "<html><div style='text-align:center;'>"
                + currentQuestion.getAnswerA()
                + "</div></html>"
        );

        answerBButton.setText(
                "<html><div style='text-align:center;'>"
                + currentQuestion.getAnswerB()
                + "</div></html>"
        );

        answerBButton.setVisible(true);
    }

    // Records the user's answer and updates the score
    private void recordAnswer(boolean answerA) {

        if (answerA) {
            introvertScore++;
        } else {
            extrovertScore++;
        }

        questionIndex++;

        if (questionIndex < questions.size()) {
            displayQuestion();
        } else {
            showResult();
        }
    }

    // Displays the final personality result
    private void showResult() {

        String result;

        if (introvertScore > extrovertScore) {
            result = "You are an Introvert!";
        } else if (extrovertScore > introvertScore) {
            result = "You are an Extrovert!";
        } else {
            result = "You have a Balanced Personality!";
        }

        questionLabel.setText(
                "<html><div style='text-align:center; width:450px;'>"
                + "<h2>Your Results</h2>"
                + "<h2>" + result + "</h2>"
                + "<br>Introvert Score: " + introvertScore
                + "<br>Extrovert Score: " + extrovertScore
                + "<br><br>Thank you for taking the quiz!"
                + "</div></html>"
        );

        answerAButton.setText("Take Quiz Again");
        answerBButton.setVisible(false);
    }

    // Resets the quiz so the user can play again
    private void restartQuiz() {

        questionIndex = 0;
        introvertScore = 0;
        extrovertScore = 0;

        displayQuestion();
    }

    // Starts the application
    public static void main(String[] args) {

        new PersonalityQuiz();
    }
}
