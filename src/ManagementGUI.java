import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Hoang Dang
 * @since 2:53 PM, 11/14/2025
 */

public class ManagementGUI extends JPanel implements ActionListener {
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final String ADD = "Add";
    private final String EDIT = "Edit";
    private final String DELETE = "Delete";
    private final String RESET = "Reset";

    public ManagementGUI() {
        //Slang word table
        setLayout(new BorderLayout());

        tableModel = SlangWordList.getInstance().getTableModel();
        table = new JTable(tableModel);

        table.setShowVerticalLines(true);
        table.setFillsViewportHeight(true);

        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(120);
        table.getColumnModel().getColumn(2).setPreferredWidth(500);

        JScrollPane tableScrollPane = new JScrollPane(table);

        //Option buttons
        JButton addButton = new JButton(ADD);
        addButton.setPreferredSize(new Dimension(100, 40));
        addButton.setFocusPainted(false);
        addButton.addActionListener(this);

        JButton editButton = new JButton(EDIT);
        editButton.setPreferredSize(new Dimension(100, 40));
        editButton.setFocusPainted(false);
        editButton.addActionListener(this);

        JButton deleteButton = new JButton(DELETE);
        deleteButton.setPreferredSize(new Dimension(100, 40));
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(this);

        JButton resetButton = new JButton(RESET);
        resetButton.setPreferredSize(new Dimension(100, 40));
        resetButton.setFocusPainted(false);
        resetButton.addActionListener(this);

        JPanel optionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        optionPanel.add(addButton);
        optionPanel.add(editButton);
        optionPanel.add(deleteButton);
        optionPanel.add(resetButton);

        JPanel optionPanelContainer = new JPanel(new GridBagLayout());
        optionPanelContainer.setBorder(BorderFactory.createEmptyBorder(3, 0, 3, 0));
        optionPanelContainer.add(optionPanel, new GridBagConstraints());

        //Title
        JLabel title = new JLabel("Slang Words Management", SwingConstants.CENTER);
        title.setFont(new Font(title.getFont().getFontName(), Font.BOLD, 18));

        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        topPanel.add(title, new GridBagConstraints());

        add(topPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
        add(optionPanelContainer, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals(ADD)) {
            AddGUI addGUI = new AddGUI(this);
            addGUI.display();

            DefaultTableModel newModel = SlangWordList.getInstance().getTableModel();
            table.setModel(newModel);

            table.getColumnModel().getColumn(0).setPreferredWidth(80);
            table.getColumnModel().getColumn(1).setPreferredWidth(120);
            table.getColumnModel().getColumn(2).setPreferredWidth(500);

            table.revalidate();
            table.repaint();
        } else if (e.getActionCommand().equals(EDIT)) {
            EditGUI editGUI = new EditGUI(this);
            editGUI.display();

            DefaultTableModel newModel = SlangWordList.getInstance().getTableModel();
            table.setModel(newModel);

            table.getColumnModel().getColumn(0).setPreferredWidth(80);
            table.getColumnModel().getColumn(1).setPreferredWidth(120);
            table.getColumnModel().getColumn(2).setPreferredWidth(500);

            table.revalidate();
            table.repaint();
        } else if (e.getActionCommand().equals(DELETE)) {
            DeleteGUI deleteGUI = new DeleteGUI(this);
            deleteGUI.display();

            DefaultTableModel newModel = SlangWordList.getInstance().getTableModel();
            table.setModel(newModel);

            table.getColumnModel().getColumn(0).setPreferredWidth(80);
            table.getColumnModel().getColumn(1).setPreferredWidth(120);
            table.getColumnModel().getColumn(2).setPreferredWidth(500);

            table.revalidate();
            table.repaint();
        } else if (e.getActionCommand().equals(RESET)) {
            ResetGUI resetGUI = new ResetGUI(this);
            resetGUI.display();

            DefaultTableModel newModel = SlangWordList.getInstance().getTableModel();
            table.setModel(newModel);

            table.getColumnModel().getColumn(0).setPreferredWidth(80);
            table.getColumnModel().getColumn(1).setPreferredWidth(120);
            table.getColumnModel().getColumn(2).setPreferredWidth(500);

            table.revalidate();
            table.repaint();
        }
    }
}
