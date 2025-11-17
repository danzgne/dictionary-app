import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.*;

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
        if (defs == null) {
            return null;
        } else {
            return new ArrayList<>(defs);
        }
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

    public ArrayList<String> getRandomSlangWord() {
        ArrayList<String> keys = new ArrayList<>(dictionary.keySet());
        int randomIndex = (int) (Math.random() * keys.size());
        String slangWord = keys.get(randomIndex);
        ArrayList<String> definitions = dictionary.get(slangWord);
        ArrayList<String> result = new ArrayList<>();
        result.add(slangWord);
        for (int i = 0; i < definitions.size(); i++) {
            result.add(definitions.get(i));
        }
        return result;
    }

    public ArrayList<String> getRandomDefinitions(String excludeSlang) {
        ArrayList<String> allDefs = new ArrayList<>();
        ArrayList<String> excludeDefs = dictionary.get(excludeSlang);

        //Collect all definitions except from the excluded slang
        for (Map.Entry<String, ArrayList<String>> entry : dictionary.entrySet()) {
            if (!entry.getKey().equals(excludeSlang)) {
                allDefs.addAll(entry.getValue());
            }
        }

        //Shuffle and pick 3 random definitions
        ArrayList<String> result = new ArrayList<>();
        ArrayList<String> shuffled = new ArrayList<>(allDefs);
        Collections.shuffle(shuffled);

        int count = 0;
        for (String def : shuffled) {
            if (count >= 3)
                break;
            if (excludeDefs == null || !excludeDefs.contains(def)) {
                result.add(def);
                count++;
            }
        }

        return result;
    }

    public ArrayList<String> getRandomSlangWords(String excludeSlang) {
        ArrayList<String> keys = new ArrayList<>(dictionary.keySet());
        keys.remove(excludeSlang);
        Collections.shuffle(keys);

        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(3, keys.size()); i++) {
            result.add(keys.get(i));
        }

        return result;
    }

    public String getOneRandomDefinition(String slangWord) {
        ArrayList<String> defs = dictionary.get(slangWord);
        if (defs == null || defs.isEmpty()) {
            return null;
        }
        int randomIndex = (int) (Math.random() * defs.size());
        return defs.get(randomIndex);
    }

}
