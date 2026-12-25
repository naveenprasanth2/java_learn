package singleton;

import java.io.Serializable;

public class Singleton1 implements Serializable, Cloneable {
   private Singleton1() {}
    private static final class Holder {
        private static final Singleton1 INSTANCE = new Singleton1();
    }
    public static Singleton1 getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
