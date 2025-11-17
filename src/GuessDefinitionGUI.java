import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

/**
 * @author Hoang Dang
 * @since 10:43 PM, 11/16/2025
 */
public class GuessDefinitionGUI extends JPanel {
    private JLabel questionLabel;
    private JLabel slangLabel;
    private JLabel scoreLabel;
    private JButton[] optionButtons;
    private JButton nextButton;
    private JButton backButton;
    private GameModeGUI parentGameMode;

    private String currentSlang;
    private String correctDefinition;
    private int correctIndex;
    private int score;
    private int totalQuestions;

    public GuessDefinitionGUI() {
        this(null);
    }

    public GuessDefinitionGUI(GameModeGUI parent) {
        this.parentGameMode = parent;
        score = 0;
        totalQuestions = 0;

        setLayout(new BorderLayout(5, 5));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        //Title panel with back button
        JPanel titlePanel = new JPanel(new BorderLayout(5, 5));

        //Top row with back button and title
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

        JLabel titleLabel = new JLabel("Guess the Definition", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        scoreLabel = new JLabel("Score: 0/0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));

        topRow.add(backButton, BorderLayout.WEST);
        topRow.add(titleLabel, BorderLayout.CENTER);
        topRow.add(scoreLabel, BorderLayout.EAST);

        questionLabel = new JLabel("What does this slang word mean?", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        titlePanel.add(topRow, BorderLayout.NORTH);
        titlePanel.add(questionLabel, BorderLayout.CENTER);

        //Slang word panel
        JPanel slangPanel = new JPanel();
        slangPanel.setLayout(new BoxLayout(slangPanel, BoxLayout.Y_AXIS));
        slangPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 2),
                new EmptyBorder(10, 15, 10, 15)
        ));

        JLabel slangTitleLabel = new JLabel("Slang Word:");
        slangTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        slangTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        slangLabel = new JLabel("");
        slangLabel.setFont(new Font("Arial", Font.BOLD, 24));
        slangLabel.setForeground(new Color(0, 102, 204));
        slangLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        slangPanel.add(slangTitleLabel);
        slangPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        slangPanel.add(slangLabel);

        //Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(2, 2, 10, 10));
        optionsPanel.setBorder(new EmptyBorder(10, 5, 10, 5));

        optionButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 12));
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
        mainContent.add(slangPanel, BorderLayout.NORTH);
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

        correctDefinition = dict.getOneRandomDefinition(currentSlang);

        //Get 3 wrong definitions
        ArrayList<String> wrongDefs = dict.getRandomDefinitions(currentSlang);

        ArrayList<String> allOptions = new ArrayList<>();
        allOptions.add(correctDefinition);
        allOptions.addAll(wrongDefs);
        Collections.shuffle(allOptions);

        correctIndex = allOptions.indexOf(correctDefinition);

        //Update UI
        slangLabel.setText(currentSlang);
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText("<html><div style='text-align: center; padding: 5px;'>"
                + allOptions.get(i) + "</div></html>");
            optionButtons[i].setEnabled(true);
            optionButtons[i].setBackground(Color.WHITE);
        }

        nextButton.setEnabled(false);
    }

    private void checkAnswer(int selectedIndex) {
        totalQuestions++;

        if (selectedIndex == correctIndex) {
            score++;
            optionButtons[selectedIndex].setBackground(new Color(144, 238, 144)); // Light green
            JOptionPane.showMessageDialog(this,
                    "Correct! Great job!",
                    "Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            optionButtons[selectedIndex].setBackground(new Color(255, 182, 193)); // Light red
            optionButtons[correctIndex].setBackground(new Color(144, 238, 144)); // Show correct
            JOptionPane.showMessageDialog(this,
                    "Wrong! The correct answer was:\n" + correctDefinition,
                    "Result",
                    JOptionPane.ERROR_MESSAGE);
        }

        //Disable all buttons
        for (JButton btn : optionButtons) {
            btn.setEnabled(false);
        }

        //Update score
        scoreLabel.setText("Score: " + score + "/" + totalQuestions);

        //Enable next button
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

