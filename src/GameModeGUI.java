import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Hoang Dang
 * @since 7:27 PM, 11/16/2025
 */
public class GameModeGUI extends JPanel implements ActionListener {
    final static String GUESS_DEFINITION = "Guess Definition";
    final static String GUESS_SLANG = "Guess Slang";

    private boolean isGameRunning = false;
    private MainMenu mainMenu;
    private JPanel menuPanel;
    private GuessDefinitionGUI guessDefGame;
    private GuessSlangGUI guessSlangGame;

    public GameModeGUI() {
        setLayout(new BorderLayout());
        menuPanel = createMenuPanel();
        guessDefGame = new GuessDefinitionGUI(this);
        guessSlangGame = new GuessSlangGUI(this);

        showMenu();
    }

    public void setMainMenu(MainMenu menu) {
        this.mainMenu = menu;
    }

    public boolean isGameRunning() {
        return isGameRunning;
    }

    private JPanel createMenuPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        //Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(new EmptyBorder(10, 10, 5, 10));

        JLabel titleLabel = new JLabel("PLAY A GAME!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(titleLabel);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        //Game 1: Guess Definition
        JPanel game1Panel = createGameOptionPanel(
            "1. Guess the Definition",
            "<html>You will be given a slang word and 4 possible definitions." +
                    "<br>Choose the correct one!</html>",
            GUESS_DEFINITION,
            new Color(100, 149, 237)
        );

        contentPanel.add(game1Panel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Game 2: Guess Slang
        JPanel game2Panel = createGameOptionPanel(
            "2. Guess the Slang Word",
            "<html>You will be given a definition and 4 possible slang words." +
                    "<br>Choose the correct one!</html>",
            GUESS_SLANG,
            new Color(72, 209, 204)
        );

        contentPanel.add(game2Panel);
        contentPanel.add(Box.createVerticalGlue());

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        return mainPanel;
    }

    private JPanel createGameOptionPanel(String title, String description, String actionCommand, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setOpaque(false);

        //Left side - text content
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descArea = new JLabel(description);
        descArea.setFont(new Font("Arial", Font.PLAIN, 12));
        descArea.setForeground(Color.DARK_GRAY);
        descArea.setOpaque(false);
        descArea.setFocusable(false);
        descArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(Box.createVerticalGlue());
        textPanel.add(titleLabel);
        textPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        textPanel.add(descArea);
        textPanel.add(Box.createVerticalGlue());

        //Right side - play button
        JButton playButton = new JButton("Play");
        playButton.setFont(new Font("Arial", Font.BOLD, 16));
        playButton.setPreferredSize(new Dimension(100, 45));
        playButton.setFocusPainted(false);
        playButton.setActionCommand(actionCommand);
        playButton.addActionListener(this);

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        buttonPanel.add(playButton, gbc);

        panel.add(textPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals(GUESS_DEFINITION)) {
            isGameRunning = true;
            if (mainMenu != null)
                mainMenu.setTopButtonsEnabled(false);
            guessDefGame.resetGame();
            removeAll();
            add(guessDefGame, BorderLayout.CENTER);
            revalidate();
            repaint();
        } else if (e.getActionCommand().equals(GUESS_SLANG)) {
            isGameRunning = true;
            if (mainMenu != null)
                mainMenu.setTopButtonsEnabled(false);
            guessSlangGame.resetGame();
            removeAll();
            add(guessSlangGame, BorderLayout.CENTER);
            revalidate();
            repaint();
        }
    }

    public void showMenu() {
        isGameRunning = false;
        if (mainMenu != null)
            mainMenu.setTopButtonsEnabled(true);
        removeAll();
        add(menuPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}

