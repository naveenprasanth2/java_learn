package singleton;

public class CloneBreak {
    public static void main(String[] args) throws CloneNotSupportedException {
        Singleton1 singleton1 = Singleton1.getInstance();
        System.out.println(singleton1);
        Singleton1 singleton2 = (Singleton1) singleton1.clone();
        System.out.println(singleton2);
    }
}
