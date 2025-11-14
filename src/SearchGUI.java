import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.plaf.basic.BasicComboBoxEditor;

/**
 * @author Hoang Dang
 * @since 9:59 AM, 11/9/2025
 */

public class SearchGUI extends JPanel implements ActionListener {
    JComboBox<String> searchBox;
    JTextField editorField;
    JTextArea resultText = new JTextArea(8, 50);

    public SearchGUI() {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        //Search section
        JPanel searchSection = new JPanel();
        searchSection.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));

        JLabel label = new JLabel("Search Word: ");

        editorField = new JTextField(10);

        SlangSearchHistory h = SlangSearchHistory.getInstance();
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
                }
                else {
                    int idx = ((String) anObject).lastIndexOf(" (");
                    if (idx > 0) anObject = ((String) anObject).substring(0, idx);
                    editorField.setText((String) anObject);
                    return;
                }
            }
        });

        editorField.setPreferredSize(new Dimension(200, 25));
        editorField.addActionListener(this);

        JButton button = new JButton("Search");
        button.setPreferredSize(new Dimension(100, 25));
        button.setFocusPainted(false);
        button.addActionListener(this);

        searchSection.add(label);
        searchSection.add(searchBox);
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
            String slangWord = editorField.getText().trim();
            if (slangWord.isEmpty()) {
                resultText.setText("");
                return;
            }

//            LocalDateTime time = LocalDateTime.now();
//            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm:ss");
            SlangSearchHistory h = SlangSearchHistory.getInstance();
            h.addRecord(slangWord);
            String newRecord = h.getMostRecentRecord();
            searchBox.insertItemAt(newRecord, 0);
            FileOperations fo = new FileOperations();
            fo.saveSlangSearchHistory(newRecord);
            if (searchBox.getItemCount() > 10) {
                searchBox.removeItemAt(searchBox.getItemCount() - 1);
            }
            searchBox.updateUI();
            editorField.setText("");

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
