/**
 * @author Hoang Dang
 * @since 11:09 PM, 11/10/2025
 */

public class SlangSearchHistory extends History {
    private static SlangSearchHistory instance;

    private SlangSearchHistory() {
        super();
        loadHistory();
    }

    public static SlangSearchHistory getInstance() {
        if (instance == null) {
            synchronized (SlangSearchHistory.class) {
                if (instance == null) {
                    instance = new SlangSearchHistory();
                }
            }
        }
        return instance;
    }

    public static SlangSearchHistory initWith() {
        synchronized (SlangSearchHistory.class) {
            if (instance == null) {
                instance = new SlangSearchHistory();
            }
            return instance;
        }
    }

    private void loadHistory() {
        FileOperations fo = new FileOperations();
        fo.loadSlangSearchHistory(this);
    }
}

