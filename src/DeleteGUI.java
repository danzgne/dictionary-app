import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * @author Hoang Dang
 * @since 12:28 PM, 11/15/2025
 */

public class DeleteGUI extends JDialog implements ActionListener {
    private JPanel parent;
    private final JTextField slangWordField;

    public DeleteGUI() {
        this.parent = null;
        slangWordField = new JTextField();
        initializeDialog();
    }

    public DeleteGUI(JPanel parent) {
        this.parent = parent;
        slangWordField = new JTextField();
        initializeDialog();
    }

    private void initializeDialog() {
        setTitle("Delete Slang Word");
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

        setMinimumSize(new Dimension(450, 150));
        pack();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Close")) {
            dispose();
            return;
        }

        String slangWord = slangWordField.getText().trim();

        if (slangWord.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a slang word.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            slangWordField.requestFocusInWindow();
            return;
        }

        SlangWordList swl = SlangWordList.getInstance();
        ArrayList<String> existingDefs = swl.findBySlangWord(slangWord);

        if (existingDefs == null) {
            JOptionPane.showMessageDialog(this,
                    "The slang word \"" + slangWord + "\" was not found.",
                    "Not Found",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete \"" + slangWord + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (option == JOptionPane.YES_OPTION) {
            saveAndClose(swl, slangWord);
        }
    }

    private void saveAndClose(SlangWordList swl, String slangWord) {
        swl.getList().remove(slangWord);
        JOptionPane.showMessageDialog(this,
                "The slang word \"" + slangWord + "\" has been deleted successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }

    public void reload() {
        slangWordField.setText("");
        slangWordField.requestFocusInWindow();
    }

    public void setParent(JPanel parent) {
        this.parent = parent;
    }
}
