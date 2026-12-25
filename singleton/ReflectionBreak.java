package singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionBreak {
    public static void main(String[] args) throws NoSuchMethodException, InstantiationException, IllegalAccessException,
            IllegalArgumentException, InvocationTargetException {
        Singleton1 singleton1 = Singleton1.getInstance();
        System.out.println(singleton1);
        Class<?> myClass = singleton1.getClass();
        Constructor<?> constructor = myClass.getDeclaredConstructor();
        constructor.setAccessible(true);
        Singleton1 singleton2 = (Singleton1) constructor.newInstance();
        System.out.println(singleton2);
    }
}
