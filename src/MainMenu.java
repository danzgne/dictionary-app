import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

/**
 * @author Hoang Dang
 * @since 9:07 AM, 11/9/2025
 */

public class MainMenu extends JPanel implements ActionListener {
    private static JFrame frame;
    private JPanel cards = new JPanel(new CardLayout());
    private JPanel menuSection;
    private JPanel randomSection;
    private JButton[] topButtons;

    final static String SEARCH = "Search";
    final static String SEARCHDEFINITONS = "Search Definitions";
    final static String MANAGEMENT  = "Management";
    final static String GAMEMODE  = "Game Mode";
    final static String SLANGHISTORY = "Slang Words History";
    final static String DEFINITIONSHISTORY = "Definitions History";

    public MainMenu() {
        setLayout(new BorderLayout());

        //Top Panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        topPanel.setBorder(new EmptyBorder(8, 12, 8, 12));

        //Search Panel
        JButton buttonSearch = new JButton(SEARCH);
        buttonSearch.setPreferredSize(new Dimension(150, 40));
        buttonSearch.setFocusPainted(false);
        buttonSearch.addActionListener(this);

        JButton buttonSearchDef = new JButton(SEARCHDEFINITONS);
        buttonSearchDef.setPreferredSize(new Dimension(150, 40));
        buttonSearchDef.setFocusPainted(false);
        buttonSearchDef.addActionListener(this);

        JButton buttonEdit = new JButton(MANAGEMENT);
        buttonEdit.setPreferredSize(new Dimension(150, 40));
        buttonEdit.setFocusPainted(false);
        buttonEdit.addActionListener(this);

        JButton gameMode = new JButton(GAMEMODE);
        gameMode.setPreferredSize(new Dimension(150, 40));
        gameMode.setFocusPainted(false);
        gameMode.addActionListener(this);

        // Store buttons for enable/disable
        topButtons = new JButton[]{buttonSearch, buttonSearchDef, buttonEdit, gameMode};

        //Add to top panel
        topPanel.add(buttonSearch);
        topPanel.add(buttonSearchDef);
        topPanel.add(buttonEdit);
        topPanel.add(gameMode);
        JScrollPane scrollTopPanel = new JScrollPane(topPanel,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        //Menu bar
        menuSection = new JPanel(new BorderLayout());
        JSeparator sep1 = new JSeparator(SwingConstants.HORIZONTAL);
        sep1.setPreferredSize(new Dimension(1, 2));
        menuSection.add(sep1, BorderLayout.SOUTH);

        JMenuBar menuBar = new JMenuBar();

        JMenu viewMenu = new JMenu("View");

        JMenu historyMenu = new JMenu("History");

        JMenuItem slangHistoryItem = new JMenuItem(SLANGHISTORY);
        JMenuItem definitionsHistoryItem = new JMenuItem(DEFINITIONSHISTORY);
        slangHistoryItem.addActionListener(this);
        definitionsHistoryItem.addActionListener(this);

        historyMenu.add(slangHistoryItem);
        historyMenu.add(definitionsHistoryItem);
        viewMenu.add(historyMenu);

        JMenu fileMenu = new JMenu("File");
        JMenuItem settingMenuItem = new JMenuItem("Settings");
        fileMenu.add(settingMenuItem);

        JMenu helpMenu = new JMenu("Help");

        JMenu aboutMenu = new JMenu("About");

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        menuBar.add(aboutMenu);
        menuSection.add(menuBar, BorderLayout.NORTH);

        //Random section
        randomSection = new JPanel(new BorderLayout());
        randomSection.add(new RandomGUI(), BorderLayout.CENTER);
        JPanel refreshPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFocusPainted(false);
        refreshPanel.add(refreshButton);
        refreshButton.addActionListener(this);

        randomSection.add(refreshPanel, BorderLayout.SOUTH);
        menuSection.add(randomSection, BorderLayout.CENTER);

        //Header wrapper: top panel + separator
        JPanel header = new JPanel(new BorderLayout());
        header.add(menuSection, BorderLayout.NORTH);
        header.add(scrollTopPanel, BorderLayout.CENTER);
        JSeparator sep2 = new JSeparator(SwingConstants.HORIZONTAL);
        sep2.setPreferredSize(new Dimension(1, 2));
        header.add(sep2, BorderLayout.SOUTH);

        //Add to content panel
        cards.add(new SearchGUI(), SEARCH);
        cards.add(new SearchDefinitionsGUI(), SEARCHDEFINITONS);
        cards.add(new ManagementGUI(), MANAGEMENT);
        GameModeGUI gameModeGUI = new GameModeGUI();
        gameModeGUI.setMainMenu(this);
        cards.add(gameModeGUI, GAMEMODE);
        cards.setBorder(new EmptyBorder(12, 12, 12, 12));

        //Add to main frames
        add(header, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        CardLayout cl = (CardLayout) (cards.getLayout());

        if (cmd.equals(MANAGEMENT)) {
            cl.show(cards, MANAGEMENT);
        } else if (cmd.equals(SEARCH)) {
            cl.show(cards, SEARCH);
        } else if (cmd.equals(SEARCHDEFINITONS)) {
            cl.show(cards, SEARCHDEFINITONS);
        } else if (cmd.equals(GAMEMODE)) {
            cl.show(cards, GAMEMODE);
        } else if (cmd.equals(SLANGHISTORY)) {
            SlangSearchHistory h = SlangSearchHistory.getInstance();
            String[] columnNames = {"No.", "Slang Word", "Timestamp"};
            h.displayHistoryTable(frame, "Slang Words Search History", columnNames);
        } else if (cmd.equals(DEFINITIONSHISTORY)) {
            DefinitionsSearchHistory d = DefinitionsSearchHistory.getInstance();
            String[] columnNames = {"No.", "Definition Keyword", "Timestamp"};
            d.displayHistoryTable(frame, "Definitions Search History", columnNames);
        } else if (cmd.equals("Refresh")) {
            // Remove old random section
            menuSection.remove(randomSection);
            
            // Create new random section
            randomSection = new JPanel(new BorderLayout());
            randomSection.add(new RandomGUI(), BorderLayout.CENTER);
            JPanel refreshPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            JButton refreshButton = new JButton("Refresh");
            refreshButton.setFocusPainted(false);
            refreshPanel.add(refreshButton);
            refreshButton.addActionListener(this);

            randomSection.add(refreshPanel, BorderLayout.SOUTH);
            menuSection.add(randomSection, BorderLayout.CENTER);
            
            // Refresh UI
            menuSection.revalidate();
            menuSection.repaint();
        }
    }

    private static void createAndShowGUI() {
        try {
            UIManager.setLookAndFeel(new NimbusLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }

        frame = new JFrame("Slang Word Dictionary");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                FileOperations fo = new FileOperations();
                fo.writeFile("resources/input.txt", SlangWordList.getInstance().getList());
                System.out.println("Data saved successfully on exit.");
            }
        });

        final Dimension minSize = new Dimension(520, 400);

        JComponent newContentPane = new MainMenu();
        newContentPane.setOpaque(true);
        newContentPane.setMinimumSize(minSize);
        frame.setContentPane(newContentPane);

        frame.pack();
        frame.setSize(new Dimension(750, 610));
        frame.setMinimumSize(minSize);

        frame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Insets insets = frame.getInsets();
                int minFrameW = minSize.width + insets.left + insets.right;
                int minFrameH = minSize.height + insets.top + insets.bottom;
                int w = frame.getWidth();
                int h = frame.getHeight();
                if (w < minFrameW || h < minFrameH) {
                    frame.setSize(Math.max(w, minFrameW), Math.max(h, minFrameH));
                }
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void run() {
        createAndShowGUI();
    }

    public void setTopButtonsEnabled(boolean enabled) {
        if (topButtons != null) {
            for (JButton btn : topButtons) {
                btn.setEnabled(enabled);
            }
        }
    }

}
