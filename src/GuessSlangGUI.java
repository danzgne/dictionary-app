import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

/**
 * @author Hoang Dang
 * @since 4:32 AM, 11/17/2025
 */
public class GuessSlangGUI extends JPanel {
    private JLabel questionLabel;
    private JLabel definitionArea;
    private JLabel scoreLabel;
    private JButton[] optionButtons;
    private JButton nextButton;
    private JButton backButton;
    private GameModeGUI parentGameMode;

    private String currentSlang;
    private String currentDefinition;
    private int correctIndex;
    private int score;
    private int totalQuestions;

    public GuessSlangGUI() {
        this(null);
    }

    public GuessSlangGUI(GameModeGUI parent) {
        this.parentGameMode = parent;
        score = 0;
        totalQuestions = 0;

        setLayout(new BorderLayout(5, 5));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel titlePanel = new JPanel(new BorderLayout(5, 5));

        JPanel topRow = new JPanel(new BorderLayout());
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setFocusPainted(false);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showEndGameDialog();
            }
        });

        JLabel titleLabel = new JLabel("Guess the Slang Word", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        scoreLabel = new JLabel("Score: 0/0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));

        topRow.add(backButton, BorderLayout.WEST);
        topRow.add(titleLabel, BorderLayout.CENTER);
        topRow.add(scoreLabel, BorderLayout.EAST);

        questionLabel = new JLabel("Which slang word matches this definition?", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        titlePanel.add(topRow, BorderLayout.NORTH);
        titlePanel.add(questionLabel, BorderLayout.CENTER);

        //Definition panel
        JPanel definitionPanel = new JPanel(new BorderLayout(5, 5));
        definitionPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 2),
                new EmptyBorder(10, 15, 10, 15)
        ));

        definitionArea = new JLabel();
        definitionArea.setFont(new Font("Arial", Font.BOLD, 14));
        definitionArea.setForeground(new Color(0, 102, 204));
        definitionArea.setHorizontalAlignment(SwingConstants.CENTER);
        definitionArea.setVerticalAlignment(SwingConstants.CENTER);

        definitionPanel.add(definitionArea, BorderLayout.CENTER);

        //Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(2, 2, 10, 10));
        optionsPanel.setBorder(new EmptyBorder(10, 5, 10, 5));

        optionButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.BOLD, 13));
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setPreferredSize(new Dimension(150, 60));
            optionButtons[i].setBackground(Color.WHITE);
            final int index = i;
            optionButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    checkAnswer(index);
                }
            });
            optionsPanel.add(optionButtons[i]);
        }

        //Bottom panel with next button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        nextButton = new JButton("Next Question");
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setPreferredSize(new Dimension(150, 35));
        nextButton.setFocusPainted(false);
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadNewQuestion();
            }
        });
        bottomPanel.add(nextButton);

        //Wrapper for options and button
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.add(optionsPanel, BorderLayout.CENTER);
        wrapperPanel.add(bottomPanel, BorderLayout.SOUTH);

        //Main content panel with ScrollPane
        JPanel mainContent = new JPanel(new BorderLayout(5, 5));
        mainContent.add(definitionPanel, BorderLayout.NORTH);
        mainContent.add(wrapperPanel, BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane(mainContent);
        scrollPane.setBorder(null);

        //Add all panels
        add(titlePanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        //Load first question
        loadNewQuestion();
    }

    private void loadNewQuestion() {
        SlangWordList dict = SlangWordList.getInstance();

        ArrayList<String> randomSlang = dict.getRandomSlangWord();
        currentSlang = randomSlang.get(0);

        currentDefinition = dict.getOneRandomDefinition(currentSlang);

        //Get 3 wrong slang words
        ArrayList<String> wrongSlangs = dict.getRandomSlangWords(currentSlang);

        ArrayList<String> allOptions = new ArrayList<>();
        allOptions.add(currentSlang);
        allOptions.addAll(wrongSlangs);
        Collections.shuffle(allOptions);

        correctIndex = allOptions.indexOf(currentSlang);

        //Update UI
        definitionArea.setText("<html><div style='text-align: center; padding: 5px;'>" +
                currentDefinition + "</div></html>");

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(allOptions.get(i));
            optionButtons[i].setEnabled(true);
            optionButtons[i].setBackground(Color.WHITE);
        }

        nextButton.setEnabled(false);
    }

    private void checkAnswer(int selectedIndex) {
        totalQuestions++;

        if (selectedIndex == correctIndex) {
            score++;
            optionButtons[selectedIndex].setBackground(new Color(144, 238, 144));
            JOptionPane.showMessageDialog(this,
                    "Correct! Great job!",
                    "Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            optionButtons[selectedIndex].setBackground(new Color(255, 182, 193));
            optionButtons[correctIndex].setBackground(new Color(144, 238, 144));
            JOptionPane.showMessageDialog(this,
                    "Wrong! The correct answer was:\n" + currentSlang,
                    "Result",
                    JOptionPane.ERROR_MESSAGE);
        }

        for (JButton btn : optionButtons) {
            btn.setEnabled(false);
        }

        scoreLabel.setText("Score: " + score + "/" + totalQuestions);

        nextButton.setEnabled(true);
    }

    private void showEndGameDialog() {
        if (totalQuestions == 0) {
            if (parentGameMode != null) {
                parentGameMode.showMenu();
            }
            return;
        }

        double percentage = (score * 100.0) / totalQuestions;
        String message = "Game Over!\n\n" +
                "Statistics:\n" +
                "Correct Answers: " + score + "\n" +
                "Wrong Answers: " + (totalQuestions - score) + "\n" +
                "Total Questions: " + totalQuestions + "\n" +
                "Success Rate: " + String.format("%.1f", percentage) + "%\n\n";

        if (percentage >= 80) {
            message += "*.* Excellent!";
        } else if (percentage >= 60) {
            message += "^.^ Good job!";
        } else if (percentage >= 40) {
            message += ":> Keep practicing!";
        } else {
            message += ":( Try again!";
        }

        JOptionPane.showMessageDialog(
                this,
                message,
                "Congratulations!",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (parentGameMode != null) {
            parentGameMode.showMenu();
        }
    }

    public void resetGame() {
        score = 0;
        totalQuestions = 0;
        scoreLabel.setText("Score: 0/0");
        loadNewQuestion();
    }
}

