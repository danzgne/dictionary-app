import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        FileOperations fo = new FileOperations();
        HashMap<String, ArrayList<String>> dictionary = new HashMap<>();
        fo.readFile("resources/slang.txt", dictionary);
        System.out.println(dictionary.size());
        fo.writeFile("resources/output.txt", dictionary);
    }
}