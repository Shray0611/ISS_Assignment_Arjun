package isswebapp.src;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserStore {
    private static final Map<String, String> USERS = new ConcurrentHashMap<>();

    static {
        USERS.put("arjun", "pass123"); // Default test user
    }

    public static boolean register(String username, String password) {
        if (USERS.containsKey(username)) {
            return false;
        }
        USERS.put(username, password);
        return true;
    }

    public static boolean isValid(String username, String password) {
        return password != null && password.equals(USERS.get(username));
    }
}