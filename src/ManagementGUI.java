import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Hoang Dang
 * @since 2:53 PM, 11/14/2025
 */

public class ManagementGUI extends JPanel implements ActionListener {
    public ManagementGUI() {
        setLayout(new BorderLayout());

        JButton addButton = new JButton("Add");
        addButton.setSize(150, 60);
        addButton.setFocusPainted(false);
        addButton.addActionListener(this);

        JButton editButton = new JButton("Edit");
        editButton.setSize(150, 60);
        editButton.setFocusPainted(false);
        editButton.addActionListener(this);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setSize(150, 60);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(this);

        JButton resetButton = new JButton("Reset");
        resetButton.setSize(150, 60);
        resetButton.setFocusPainted(false);
        resetButton.addActionListener(this);

        JPanel optionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        optionPanel.add(addButton);
        optionPanel.add(editButton);
        optionPanel.add(deleteButton);
        optionPanel.add(resetButton);

        JPanel contentPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JLabel titleLabel = new JLabel("Slang word: ");
        titleLabel.setPreferredSize(new Dimension(80, 100));
        JTextField wordField = new JTextField(10);
        wordField.setPreferredSize(new Dimension(300, 30));

        contentPanel.add(titleLabel);
        contentPanel.add(wordField);

        add(contentPanel, BorderLayout.NORTH);
        add(optionPanel, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {

    }
}
