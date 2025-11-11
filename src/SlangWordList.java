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
        this("resources/slang.txt");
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
//                    if (def.toLowerCase().contains(keyword)) {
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


}
