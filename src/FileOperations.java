import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * @author Hoang Dang
 * @since 6:18 PM, 11/8/2025
 */

public class FileOperations {
    public void readFile(String filePath, HashMap<String, ArrayList<String>> dictionary) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
//            long num = 1;
            while ((line = br.readLine()) != null) {
                String regress = "`|\\|\\s";
                String[] dict = line.split(regress);
                if (dict.length == 1) {
                    continue;
                }
                String key = dict[0];
                ArrayList<String> definitions = new ArrayList<>();
                for (int i = 1; i < dict.length; i++) {
                    if (!dict[i].isEmpty()) {
                        definitions.add(dict[i]);
                    }
                }
                dictionary.put(key, definitions);
//                ArrayList<String> test = dictionary.put(key, definitions);
//                if (test != null) {
//                    System.out.println("Duplicate key " + num++ + " found: " + key);
//                }
//                for (int i = 0; i < definitions.size(); i++) {
//                    System.out.println("Key: " + key + " - Definition " + (i + 1) + ": " + definitions.get(i));
//                }
            }
        } catch (IOException ioe) {
            System.out.println("Error opening file " + filePath);
        }
    }

    public void writeFile(String filePath, HashMap<String, ArrayList<String>> dictionary) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("Slag`Meaning");
            bw.newLine();
            for (Map.Entry<String, ArrayList<String>> entry : dictionary.entrySet()) {
                String key = entry.getKey();
                ArrayList<String> definitions = entry.getValue();
                StringBuilder line = new StringBuilder(key);
                line.append("`");
                for (int i = 0; i < definitions.size(); i++) {
                    line.append(definitions.get(i));
                    if (i != definitions.size() - 1) {
                        line.append("| ");
                    }
                }
                bw.write(line.toString());
                bw.newLine();
            }
        } catch (IOException ioe) {
            System.out.println("Error writing file " + filePath);
        }
    }

    public void saveSlangSearchHistory(String newRecord) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("resources/slang_search_history.txt", true))) {
            bw.write(newRecord);
            bw.newLine();
        } catch (IOException ioe) {
            System.out.println("Error writing slang search history file.");
        }
    }

    public void saveDefinitionsSearchHistory(String newRecord) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("resources/definitions_search_history.txt", true))) {
            bw.write(newRecord);
            bw.newLine();
        } catch (IOException ioe) {
            System.out.println("Error writing definitions search history file.");
        }
    }

    public void loadSlangSearchHistory(History h) {
        try (BufferedReader br = new BufferedReader(new FileReader("resources/slang_search_history.txt"))) {
            String line;
            ArrayList<String> records = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                records.add(line);
            }
            h.setRecords(records);
        } catch (IOException ioe) {
            System.out.println("Error reading slang search history file.");
        }
    }

    public void loadDefinitionsSearchHistory(History h) {
        try (BufferedReader br = new BufferedReader(new FileReader("resources/definitions_search_history.txt"))) {
            String line;
            ArrayList<String> records = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                records.add(line);
            }
            h.setRecords(records);
        } catch (IOException ioe) {
            System.out.println("Error reading definitions search history file.");
        }
    }

    public void saveTodayWord(String word) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("resources/today_word.bin"))) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate now = LocalDate.now();
            String today = dtf.format(now);
            dos.writeUTF(today);
            dos.writeUTF(word);
        } catch (IOException ioe) {
            System.out.println("Error writing today's slang word file.");
        }
    }

    public void loadTodayWord(ArrayList<String> output) {
        try (DataInputStream dis = new DataInputStream(new FileInputStream("resources/today_word.bin"))) {
            String date = dis.readUTF();
            String slangWord = dis.readUTF();
            if (!date.isEmpty()) {
                output.add(date);
                output.add(slangWord);
            }
        } catch (IOException ioe) {
            System.out.println("Error reading today's slang word file.");
            output.add("");
            output.add("");
        }
    }
}
