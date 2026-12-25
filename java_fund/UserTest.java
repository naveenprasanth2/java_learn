package java_fund;

public class UserTest {
    private static final UserCache userCache = new UserCache();

    public static void main(String[] args) {
        User user = new User(10, "naveen");
        User user2 = new User(11, "prasanth");
        userCache.put(user);
        userCache.put(user2);
        System.out.println(userCache);
    }
}
