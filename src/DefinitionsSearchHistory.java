/**
 * @author Hoang Dang
 * @since 11:09 PM, 11/10/2025
 */

public class DefinitionsSearchHistory extends History {
    private static DefinitionsSearchHistory instance;

    private DefinitionsSearchHistory() {
        super();
        loadHistory();
    }

    public static DefinitionsSearchHistory getInstance() {
        if (instance == null) {
            synchronized (DefinitionsSearchHistory.class) {
                if (instance == null) {
                    instance = new DefinitionsSearchHistory();
                }
            }
        }
        return instance;
    }

    public static DefinitionsSearchHistory initWith() {
        synchronized (DefinitionsSearchHistory.class) {
            if (instance == null) {
                instance = new DefinitionsSearchHistory();
            }
            return instance;
        }
    }

    private void loadHistory() {
        FileOperations fo = new FileOperations();
        fo.loadDefinitionsSearchHistory(this);
    }
}

