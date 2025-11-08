import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Initialize
        FileOperations fo = new FileOperations();
        Scanner scan = new Scanner(System.in);
        SlangWordList swl = new SlangWordList();
        fo.readFile("resources/slang.txt", swl.getList());
        //User interaction
        while (true) {
            System.out.print("Which function would you like to perform? ");
            String choice = scan.nextLine();
            if (choice.equals("exit")) {
                break;
            } else if (choice.equals("find_slang")) {
                //Function 1: Find by slang word
                System.out.print("Enter a slang word to search: ");
                String slangWord = scan.nextLine();
                ArrayList<String> def = new ArrayList<>();
                def = swl.findBySlangWord(slangWord);
                if (def != null) {
                    System.out.println("Definitions for '" + slangWord + "':");
                    ArrayList<String> definitions = swl.getList().get(slangWord);
                    for (String definition : definitions) {
                        System.out.println("- " + definition);
                    }
                } else {
                    System.out.println("Slang word '" + slangWord + "' not found.");
                }
            }
        }

        fo.writeFile("resources/output.txt", swl.getList());
        scan.close();
    }
}