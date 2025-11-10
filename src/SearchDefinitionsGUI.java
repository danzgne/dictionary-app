import javax.swing.*;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.*;
//import javax.swing.text.DefaultHighlighter;
//import javax.swing.text.Highlighter;
//import javax.swing.text.BadLocationException;
//import javax.swing.text.JTextComponent;

/**
 * @author Hoang Dang
 * @since 1:15 PM, 11/9/2025
 */

public class SearchDefinitionsGUI extends JPanel implements DocumentListener {
    private final JTextField searchField = new JTextField(20);
    private final JTextArea resultText = new JTextArea(8, 50);

    public SearchDefinitionsGUI() {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        //Search section
        JPanel searchSection = new JPanel();
        searchSection.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));

        JLabel label = new JLabel("Search Definition: ");

        searchField.setPreferredSize(new Dimension(100, 25));
        searchField.getDocument().addDocumentListener(this);

        searchSection.add(label);
        searchSection.add(searchField);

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

    public void insertUpdate(DocumentEvent e) {
        searchDefinitions();
    }

    public void removeUpdate(DocumentEvent e) {
        searchDefinitions();
    }

    public void changedUpdate(DocumentEvent e) {
        searchDefinitions();
    }

    public void searchDefinitions() {
        String keyword = searchField.getText().trim().toLowerCase();

        SlangWordList swl = SlangWordList.getInstance();
        String results = swl.findByDefinitions(keyword);

        if (keyword.isEmpty()) {
            resultText.setText("");
//            removeHighlights(resultText);
        } else if (results.isEmpty()) {
            resultText.setText("No slang words found for: " + keyword);
//            removeHighlights(resultText);
        } else {
            resultText.setText(results);
//            highlight(resultText, keyword);
        }
    }

//    private void removeHighlights(JTextComponent textComp) {
//        Highlighter hl = textComp.getHighlighter();
//        hl.removeAllHighlights();
//    }

//    private void highlight(JTextArea textComp, String patternLower) {
//        if (patternLower == null || patternLower.isEmpty()) {
//            removeHighlights(textComp);
//            return;
//        }
//
//        Highlighter hl = textComp.getHighlighter();
//        Highlighter.HighlightPainter painter = new DefaultHighlighter.DefaultHighlightPainter(Color.GREEN);
//        hl.removeAllHighlights();
//
//        String textLower = textComp.getText().toLowerCase();
//        int index = textLower.indexOf(patternLower);
//        while (index >= 0) {
//            int end = index + patternLower.length();
//            try {
//                hl.addHighlight(index, end, painter);
//            } catch (BadLocationException ble) {
//                ble.printStackTrace();
//            }
//            index = textLower.indexOf(patternLower, end);
//        }
//    }

}
