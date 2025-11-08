import java.util.ArrayList;
import java.util.HashMap;

/**
 * @author Hoang Dang
 * @since 12:57 PM, 11/4/2025
 */

public class SlangWordList {
    private HashMap<String, ArrayList<String>> dictionary;
    public SlangWordList() {
        dictionary = new HashMap<>();
    }

    public HashMap<String, ArrayList<String>> getList() {
        return dictionary;
    }

    public ArrayList<String> findBySlangWord(String word) {
        return dictionary.get(word);
    }

//    public boolean findByDefinition(String definition) {
//
//    }

}
