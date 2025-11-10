import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * @author Hoang Dang
 * @since 9:07 AM, 11/9/2025
 */

public class MainMenu extends JPanel implements ActionListener {
    JPanel cards = new JPanel(new CardLayout());

    final static String SEARCHPANEL = "Search";
    final static String SEARCHDEFINITONSPANEL = "Search Definitions";
    final static String EDITPANEL  = "Edit";

    public MainMenu() {
        super(new BorderLayout());
        //Top Panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        topPanel.setBorder(new EmptyBorder(8, 12, 8, 12));

        //Search Panel
        JButton buttonSearch = new JButton("Search");
        buttonSearch.setFocusPainted(false);
        buttonSearch.addActionListener(this);

        JButton buttonSearchDef = new JButton("Search Definitions");
        buttonSearchDef.setFocusPainted(false);
        buttonSearchDef.addActionListener(this);

        JButton buttonEdit = new JButton("Edit");
        buttonEdit.setFocusPainted(false);
        buttonEdit.addActionListener(this);


        //Add to top panel
        topPanel.add(buttonSearch);
        topPanel.add(buttonSearchDef);
        topPanel.add(buttonEdit);

        //Header wrapper: top panel + separator
        JPanel header = new JPanel(new BorderLayout());
        header.add(topPanel, BorderLayout.NORTH);
        JSeparator sep = new JSeparator(SwingConstants.HORIZONTAL);
        sep.setPreferredSize(new Dimension(1, 2));
        header.add(sep, BorderLayout.SOUTH);

        //Add to content panel
        cards.add(new SearchGUI(), SEARCHPANEL);
        cards.add(new SearchDefinitionsGUI(), SEARCHDEFINITONSPANEL);
        cards.add(new JLabel("HELLO"), EDITPANEL);
        cards.setBorder(new EmptyBorder(12, 12, 12, 12));

        //Add to main frames
        add(header, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        System.out.println("cmd: " + cmd);
        CardLayout cl = (CardLayout) (cards.getLayout());

        if (cmd.equals(EDITPANEL)) {
            cl.show(cards, EDITPANEL);
        } else if (cmd.equals(SEARCHPANEL)) {
            cl.show(cards, SEARCHPANEL);
        } else if (cmd.equals(SEARCHDEFINITONSPANEL)) {
            cl.show(cards, SEARCHDEFINITONSPANEL);
        }
    }

    private static void createAndShowGUI() {
        //Make sure we have nice window decorations.
        JFrame.setDefaultLookAndFeelDecorated(true);

        //Create and set up the window.
        JFrame frame = new JFrame("Slang Word Dictionary");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(new Dimension(700, 600));

        //Create and set up the content pane.
        JComponent newContentPane = new MainMenu();
        newContentPane.setOpaque(true); //content panes must be opaque
        frame.setContentPane(newContentPane);

        //Display the window.
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void run() {
        createAndShowGUI();
    }

}
