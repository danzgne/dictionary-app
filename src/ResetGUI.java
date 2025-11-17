import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * @author Hoang Dang
 * @since 11:23 PM, 11/15/2025
 */

public class ResetGUI extends JDialog implements ActionListener {
    private JPanel parent;

    public ResetGUI() {
        this.parent = null;
        initializeDialog();
    }

    public ResetGUI(JPanel parent) {
        this.parent = parent;
        initializeDialog();
    }

    private void initializeDialog() {
        setTitle("Reset Slang Words");
        setModal(true);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        //Message panel
        JLabel messageLabel = new JLabel("<html>This will reset all slang words to the original state.<br>Are you sure you want to continue?</html>");
        messageLabel.setFont(messageLabel.getFont().deriveFont(13f));
        content.add(messageLabel, BorderLayout.CENTER);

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

        int option = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to reset all slang words?",
                "Confirm Reset",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (option == JOptionPane.YES_OPTION) {
            SlangWordList swl = SlangWordList.getInstance();

            swl.reload();

            JOptionPane.showMessageDialog(this,
                    "All slang words have been reset to the original state.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            dispose();
        }
    }

    public void setParent(JPanel parent) {
        this.parent = parent;
    }
}
