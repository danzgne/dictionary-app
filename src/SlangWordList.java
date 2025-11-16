import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Hoang Dang
 * @since 12:57 PM, 11/4/2025
 */

public class SlangWordList {
    private static volatile SlangWordList instance;
    private HashMap<String, ArrayList<String>> dictionary;
    private String sourcePath;

    private SlangWordList() {
        this("resources/input.txt");
    }

    private SlangWordList(String sourcePath) {
        this.sourcePath = sourcePath;
        FileOperations fo = new FileOperations();
        dictionary = new HashMap<>();
        fo.readFile(sourcePath, dictionary);

    }

    public static SlangWordList getInstance() {
        if (instance == null) {
            synchronized (SlangWordList.class) {
                if (instance == null) {
                    instance = new SlangWordList();
                }
            }
        }
        return instance;
    }

    public static SlangWordList initWith(String path) {
        synchronized (SlangWordList.class) {
            if (instance == null) {
                instance = new SlangWordList(path);
            }
            return instance;
        }
    }

    public HashMap<String, ArrayList<String>> getList() {
        return dictionary;
    }

    public ArrayList<String> findBySlangWord(String word) {
        ArrayList<String> defs = dictionary.get(word);
        return defs == null ? null : new ArrayList<>(defs);
    }

    public String findByDefinitions(String keyword) {
        KMPMatcher kmp = new KMPMatcher();
        keyword = keyword.toLowerCase();
        StringBuilder results = new StringBuilder();
        if (!keyword.isEmpty()) {
            for (Map.Entry<String, ArrayList<String>> entry : this.dictionary.entrySet()) {
                String slang = entry.getKey();
                ArrayList<String> defs = entry.getValue();

                for (String def : defs) {
                    if (kmp.contains(def.toLowerCase(), keyword)){
                        results.append(slang)
                                .append(" : ")
                                .append(def)
                                .append("\n");
                    }
                }
            }
        }
        return results.toString();
    }

    public Object[][] getDataAsTable() {
        Object[][] data = new Object[dictionary.size()][3];
        int index = 0;
        for (Map.Entry<String, ArrayList<String>> entry : dictionary.entrySet()) {
            String slang = entry.getKey();
            ArrayList<String> defs = entry.getValue();
            StringBuilder defStr = new StringBuilder();
            for (int i = 0; i < defs.size(); i++) {
                defStr.append(defs.get(i));
                if (i != defs.size() - 1) {
                    defStr.append(" | ");
                }
            }
            data[index][0] = index + 1;
            data[index][1] = slang;
            data[index][2] = defStr.toString();
            index++;
        }
        return data;
    }

    public DefaultTableModel getTableModel() {
        String[] columnNames = {"No.", "Slang Word", "Definition(s)"};
        DefaultTableModel model = new DefaultTableModel(getDataAsTable(), columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        return model;
    }

    public void reload() {
        dictionary.clear();
        FileOperations fo = new FileOperations();
        fo.readFile("resources/slang.txt", dictionary);
    }

    public String getRandomSlangWord() {
        ArrayList<String> keys = new ArrayList<>(dictionary.keySet());
        int randomIndex = (int) (Math.random() * keys.size());
        String slangWord = keys.get(randomIndex);
        ArrayList<String> definitions = dictionary.get(slangWord);
        StringBuilder result = new StringBuilder(slangWord).append(" : ");
        for (int i = 0; i < definitions.size(); i++) {
            result.append(definitions.get(i));
            if (i != definitions.size() - 1) {
                result.append(" | ");
            }
        }
        return result.toString();
    }
}
