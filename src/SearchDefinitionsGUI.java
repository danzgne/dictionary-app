import javax.swing.*;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.plaf.basic.BasicComboBoxEditor;

/**
 * @author Hoang Dang
 * @since 1:15 PM, 11/9/2025
 */

public class SearchDefinitionsGUI extends JPanel implements DocumentListener, ActionListener {
    JComboBox<String> searchBox = new JComboBox<>();
    JTextField  editorField = new JTextField(20);
    private final JTextArea resultText = new JTextArea(8, 50);

    public SearchDefinitionsGUI() {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        //Search section
        JPanel searchSection = new JPanel();
        searchSection.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));

        JLabel label = new JLabel("Search Definition: ");

        editorField.setPreferredSize(new Dimension(100, 25));
        editorField.getDocument().addDocumentListener(this);

        JButton saveButton = new JButton("Save history");
        saveButton.setPreferredSize(new Dimension(100, 25));
        saveButton.setFocusPainted(false);
        saveButton.addActionListener(this);

        DefinitionsSearchHistory h = DefinitionsSearchHistory.getInstance();
        ArrayList<String> recentSearches = h.getRecentRecords();
        String[] recentSearchesArray = recentSearches.toArray(new String[0]);
        searchBox = new JComboBox<>(recentSearchesArray);
        searchBox.setSelectedIndex(-1);
        searchBox.setSelectedItem(null);
        searchBox.setEditable(true);
        searchBox.setPreferredSize(new Dimension(240, 26));
        searchBox.setEditor(new BasicComboBoxEditor() {
            @Override
            public Component getEditorComponent() {
                return editorField;
            }
            @Override
            public Object getItem() {
                return searchBox.getSelectedItem();
            }
            @Override
            public void setItem(Object anObject) {
                anObject = searchBox.getSelectedItem();
                if (anObject == null) {
                    return;
                } else {
                    int idx = ((String) anObject).lastIndexOf(" (");
                    if (idx > 0) anObject = ((String) anObject).substring(0, idx);
                }
                editorField.setText((String) anObject);
            }
        });

        searchSection.add(label);
        searchSection.add(searchBox);
        searchSection.add(saveButton);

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
        String keyword = editorField.getText().trim();
        if (!keyword.isEmpty()) {
            DefinitionsSearchHistory h = DefinitionsSearchHistory.getInstance();
            h.addRecord(keyword);
            String newRecord = h.getMostRecentRecord();
            searchBox.insertItemAt(newRecord, 0);
            FileOperations fo = new FileOperations();
            fo.saveDefinitionsSearchHistory(newRecord);
            if (searchBox.getItemCount() > 10) {
                searchBox.removeItemAt(searchBox.getItemCount() - 1);
            }
            searchBox.updateUI();
            editorField.setText("");
        }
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
        String keyword = editorField.getText().trim().toLowerCase();

        SlangWordList swl = SlangWordList.getInstance();
        String results = swl.findByDefinitions(keyword);

        if (keyword.isEmpty()) {
            resultText.setText("");
        } else if (results.isEmpty()) {
            resultText.setText("No slang words found for: " + keyword);
        } else {
            resultText.setText(results);
        }
    }
}
