package demo.new_util;

import java.util.HashMap;
import java.util.Map;

public class TempStorage {
    private static final Map<String, String> data = new HashMap<>();

    public TempStorage() {
        // Constructor for initializing TempStorage class
    }

    public void addData(String key, String value) {
        data.put(key, value);
    }

    public String getData(String key) {
        return data.get(key);
    }

    public void clear() {
        data.clear();
    }
}
