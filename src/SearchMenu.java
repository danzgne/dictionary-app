import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * @author Hoang Dang
 * @since 9:59 AM, 11/9/2025
 */

public class SearchMenu extends JPanel implements ActionListener {
    JTextField search = new JTextField(20);
    JTextArea resultText = new JTextArea(8, 50);

    public SearchMenu() {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        //Search section
        JPanel searchSection = new JPanel();
        searchSection.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));

        JLabel label = new JLabel("Search Word: ");

        search.setPreferredSize(new Dimension(100, 25));
        search.addActionListener(this);

        JButton button = new JButton("Search");
        button.setPreferredSize(new Dimension(100, 25));
        button.setFocusPainted(false);
        button.addActionListener(this);

        searchSection.add(label);
        searchSection.add(search);
        searchSection.add(button);

        //Result section
        JPanel resultSection = new JPanel(new BorderLayout());
        resultSection.setBorder(BorderFactory.createTitledBorder("Result"));

        resultText.setEditable(false);
        resultText.setLineWrap(true);
        resultText.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(resultText,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setPreferredSize(new Dimension(600, 160));

        resultSection.add(scroll, BorderLayout.CENTER);

        add(searchSection, BorderLayout.NORTH);
        add(resultSection, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String slangWord = search.getText().trim();
        if (slangWord.isEmpty()) {
            resultText.setText("Please enter a word to search.");
            return;
        }

        SlangWordList swl = SlangWordList.getInstance();
        ArrayList<String> definitions = swl.findBySlangWord(slangWord);
        if (definitions != null && !definitions.isEmpty()) {
            StringBuilder result = new StringBuilder("Definitions for '" + slangWord + "':\n");
            for (String def : definitions) {
                result.append("- ").append(def).append("\n");
            }
            resultText.setText(result.toString());
        } else {
            resultText.setText("No definitions found for '" + slangWord + "'.");
        }
    }

}
