import java.util.ArrayList;
import java.util.HashMap;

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

//    public ArrayList<String> findByDefinition(String keyword) {
//        ArrayList<String> results = new ArrayList<>();
//        for (String key : dictionary.keySet()) {
//            ArrayList<String> definitions = dictionary.get(key);
//            for (String definition : definitions) {
//                if (definition.toLowerCase().contains(keyword.toLowerCase())) {
//                    results.add(key);
//                    break;
//                }
//            }
//        }
//        return results;
//    }

}
