import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 * @author Hoang Dang
 * @since 11:09 PM, 11/10/2025
 */

public abstract class History {
    protected ArrayList<String> records;

    protected History() {
        records = new ArrayList<>();
    }

    public ArrayList<String> getRecords() {
        return records;
    }

    public void setRecords(ArrayList<String> records) {
        this.records = records;
    }

    public void addRecord(String slangWord) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String timestamp = dtf.format(now);
        String record = slangWord + " (" + timestamp + ")";
        records.add(record);
    }

    public ArrayList<String> getRecentRecords() {
        int size = records.size();
        ArrayList<String> reversed;
        if (size <= 10)
            reversed = new ArrayList<>(records);
        else
            reversed = new ArrayList<>(records.subList(size - 10, size));
        Collections.reverse(reversed);
        return reversed;
    }

    public String getMostRecentRecord() {
        if (records.isEmpty()) {
            return null;
        }
        return records.get(records.size() - 1);
    }

    private String getSearchTerm(String record) {
        int idx = record.lastIndexOf(" (");
        if (idx > 0) {
            return record.substring(0, idx);
        }
        return record;
    }

    private String getTimestamp(String record) {
        int idx = record.lastIndexOf(" (");
        if (idx > 0) {
            return record.substring(idx + 2, record.length() - 1);
        }
        return "";
    }

    private Object[][] getHistoryTableData() {
        Object[][] data = new Object[records.size()][3];
        for (int i = 0; i < records.size(); i++) {
            data[i][0] = i + 1;
            data[i][1] = getSearchTerm(records.get(i));
            data[i][2] = getTimestamp(records.get(i));
        }
        return data;
    }

    public void displayHistoryTable(JFrame parent, String title, String... columnNames) {
        JDialog dialog = new JDialog(parent, title, true);
//        dialog.setUndecorated(true);
        dialog.setSize(700, 500);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        //Get history data
        SlangSearchHistory h = SlangSearchHistory.getInstance();
        Object[][] data = getHistoryTableData();
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setShowVerticalLines(true);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton cancelButton = new JButton("Close");
        cancelButton.setMnemonic('C');
        cancelButton.setPreferredSize(new Dimension(100, 40));
        cancelButton.setFocusPainted(false);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        bottomPanel.add(cancelButton);

        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(bottomPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

}
