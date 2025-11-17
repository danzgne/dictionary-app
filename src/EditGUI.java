import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * @author Hoang Dang
 * @since 12:28 PM, 11/15/2025
 */

public class EditGUI extends JDialog implements ActionListener {
    private JPanel parent;
    private final JTextField slangWordField;
    private final JTextArea definitionArea;

    public EditGUI() {
        this.parent = null;
        slangWordField = new JTextField();
        definitionArea = new JTextArea();
        initializeDialog();
    }

    public EditGUI(JPanel parent) {
        this.parent = parent;
        slangWordField = new JTextField();
        definitionArea = new JTextArea();
        initializeDialog();
    }

    private void initializeDialog() {
        setTitle("Edit Slang Word");
        setModal(true);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        //Input fields panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;

        //Slang word label and field
        JLabel slangLabel = new JLabel("Slang word:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        inputPanel.add(slangLabel, gbc);

        slangWordField.setPreferredSize(new Dimension(250, 30));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;
        inputPanel.add(slangWordField, gbc);

        //Definition label and area
        JLabel defLabel = new JLabel("New definition:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.weighty = 0;
        inputPanel.add(defLabel, gbc);

        definitionArea.setLineWrap(true);
        definitionArea.setWrapStyleWord(true);
        definitionArea.setFont(definitionArea.getFont().deriveFont(12f));
        JScrollPane scrollPane = new JScrollPane(definitionArea,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        inputPanel.add(scrollPane, gbc);

        content.add(inputPanel, BorderLayout.CENTER);

        //Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton okButton = new JButton("OK");
        okButton.setMnemonic('O');
        okButton.setPreferredSize(new Dimension(80, 35));
        okButton.addActionListener(this);

        JButton closeButton = new JButton("Close");
        closeButton.setMnemonic('C');
        closeButton.setPreferredSize(new Dimension(80, 35));
        closeButton.addActionListener(this);

        buttonPanel.add(okButton);
        buttonPanel.add(closeButton);

        content.add(buttonPanel, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);

        getRootPane().setDefaultButton(okButton);

        setMinimumSize(new Dimension(450, 300));
        pack();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Close")) {
            dispose();
            return;
        }

        String slangWord = slangWordField.getText().trim();
        String definition = definitionArea.getText().trim();

        //Validate input
        if (slangWord.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a slang word.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            slangWordField.requestFocusInWindow();
            return;
        }

        if (definition.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a definition.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            definitionArea.requestFocusInWindow();
            return;
        }

        //Check if word exists
        SlangWordList swl = SlangWordList.getInstance();
        ArrayList<String> existingDefs = swl.findBySlangWord(slangWord);

        if (existingDefs == null) {
            //Word not found
            JOptionPane.showMessageDialog(this,
                    "The slang word \"" + slangWord + "\" was not found.",
                    "Not Found",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        //Overwrite definitions with the provided one
        ArrayList<String> definitions = new ArrayList<>();
        definitions.add(definition);
        saveAndClose(swl, slangWord, definitions);
    }

    private void saveAndClose(SlangWordList swl, String slangWord, ArrayList<String> definitions) {
        swl.getList().put(slangWord, definitions);

        JOptionPane.showMessageDialog(this,
                "Slang word edited successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }

    public void reload() {
        slangWordField.setText("");
        definitionArea.setText("");
        slangWordField.requestFocusInWindow();
    }

    public void setParent(JPanel parent) {
        this.parent = parent;
    }
}
