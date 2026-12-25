package java_fund;

import java.util.HashMap;
import java.util.Objects;

public class UserCache extends HashMap<String, User> {
    public User put(User value) {
        Objects.requireNonNull(value);
        String key = String.valueOf(value.id());
        return super.put(key, value);
    }
}
