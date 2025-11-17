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
    private JLabel slangWordLabel;

    public RandomGUI() {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        JPanel mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel label = new JLabel("<<Today's Slang Word>>");;
        label.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(label);

        JPanel slangWordPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        getTodaySlangWord();
        slangWordLabel = new JLabel(todaySlangWord);
        slangWordLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        slangWordPanel.add(slangWordLabel);

        add(mainPanel, BorderLayout.NORTH);
        add(slangWordPanel, BorderLayout.CENTER);
    }

    private void getTodaySlangWord() {
        FileOperations fo = new FileOperations();
        //Get today's date
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate today = LocalDate.now();
        todayStringFormat = dtf.format(today);

        //Load saved data
        ArrayList<String> savedData = new ArrayList<>();
        fo.loadTodayWord(savedData);

        //Extract slang word from saved data
        int idx = savedData.get(1).indexOf(" : ");
        String savedSlangWord = savedData.get(1).substring(0, idx);
        String defSaved = savedData.get(1).substring(idx + 3);
        if (SlangWordList.getInstance().findBySlangWord(savedSlangWord) != null) {
            ArrayList<String> definitions = SlangWordList.getInstance().findBySlangWord(savedSlangWord);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < definitions.size(); i++) {
                s.append(definitions.get(i));
                if (i != definitions.size() - 1) {
                    s.append(" | ");
                }
            }
            if (!s.toString().equals(defSaved)) {
                savedData.set(1, "");
            }
        }


        if (!todayStringFormat.equals(savedData.get(0)) || savedData.get(1).isEmpty()
                || SlangWordList.getInstance().findBySlangWord(savedSlangWord) == null) {
            ArrayList<String> todayWord = SlangWordList.getInstance().getRandomSlangWord();
            StringBuilder s = new StringBuilder();
            s.append(todayWord.get(0));
            s.append(" : ");
            for (int i = 1; i < todayWord.size(); i++) {
                s.append(todayWord.get(i));
                if (i != todayWord.size() - 1) {
                    s.append(" | ");
                }
            }
            todaySlangWord = s.toString();
            fo.saveTodayWord(todaySlangWord);
        } else {
            todaySlangWord = savedData.get(1);
        }
    }

    public void reload() {
        getTodaySlangWord();
        if (slangWordLabel != null) {
            slangWordLabel.setText(todaySlangWord);
        }
    }
}
