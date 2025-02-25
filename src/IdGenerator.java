import java.util.HashMap;
import java.util.Map;

public class IdGenerator {
    private static Map<String, Integer> lastIds = new HashMap<>();

    public static synchronized int getNextId(String prefix) {
        int lastId = lastIds.getOrDefault(prefix, 0);
        lastIds.put(prefix, lastId + 1);
        return lastId + 1;
    }
} 