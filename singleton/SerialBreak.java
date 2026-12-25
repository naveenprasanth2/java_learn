package singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerialBreak {
    public static void main(String[] args) throws ClassNotFoundException, IOException{
        Singleton1 singleton1 = Singleton1.getInstance();
        System.out.println(singleton1);
        ObjectOutputStream op = new ObjectOutputStream(new FileOutputStream("ser.ser"));
        op.writeObject(singleton1);
        ObjectInputStream oi = new ObjectInputStream(new FileInputStream("ser.ser"));
        Singleton1 singleton2 = (Singleton1) oi.readObject();
        System.out.println(singleton2);
    }
}
