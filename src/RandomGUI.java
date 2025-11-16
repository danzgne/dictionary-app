import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * @author Hoang Dang
 * @since 10:27 AM, 11/16/2025
 */

public class RandomGUI extends JPanel {
    private String todayStringFormat;
    private String todaySlangWord;
    public RandomGUI() {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        JPanel mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel label = new JLabel("<<Today's Slang Word>>");;
        label.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(label);

        JPanel slangWordPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        getTodaySlangWord();
        JLabel slangWordLabel = new JLabel(todaySlangWord);
        slangWordLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        slangWordPanel.add(slangWordLabel);

        add(mainPanel, BorderLayout.NORTH);
        add(slangWordPanel, BorderLayout.CENTER);
    }

    private void getTodaySlangWord() {
        FileOperations fo = new FileOperations();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate today = LocalDate.now();
        todayStringFormat = dtf.format(today);
        ArrayList<String> savedData = new ArrayList<>();
        fo.loadTodayWord(savedData);
        if (!todayStringFormat.equals(savedData.get(0)) || savedData.get(1).isEmpty()) {
            todaySlangWord = SlangWordList.getInstance().getRandomSlangWord();
            fo.saveTodayWord(todaySlangWord);
        } else {
            todaySlangWord = savedData.get(1);
        }
    }
}
