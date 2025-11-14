import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 * @author Hoang Dang
 * @since 11:09 PM, 11/10/2025
 */

public abstract class History {
    protected ArrayList<String> records;

    protected History() {
        records = new ArrayList<>();
    }

    public ArrayList<String> getRecords() {
        return records;
    }

    public void setRecords(ArrayList<String> records) {
        this.records = records;
    }

    public void addRecord(String slangWord) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String timestamp = dtf.format(now);
        String record = slangWord + " (" + timestamp + ")";
        records.add(record);
    }

    public ArrayList<String> getRecentRecords() {
        int size = records.size();
        ArrayList<String> reversed;
        if (size <= 10)
            reversed = new ArrayList<>(records);
        else
            reversed = new ArrayList<>(records.subList(size - 10, size));
        Collections.reverse(reversed);
        return reversed;
    }

    public String getMostRecentRecord() {
        if (records.isEmpty()) {
            return null;
        }
        return records.get(records.size() - 1);
    }
}
