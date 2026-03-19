package multi_threding.synchronized_block;

import java.util.function.Consumer;

public class SynchronizedLambdaMain {
    public static void main(String[] args) {
        Runnable r = () -> {
            SynchronizedLambda.setObject(new Object());
            SynchronizedLambda.consumeObject((obj) -> {
                synchronized (SynchronizedLambda.class) {
                    System.out.println(obj);
                }
            });
        };

        Thread thread1 = new Thread(r);
        thread1.start();
        Thread thread2 = new Thread(r);
        thread2.start();
    }
}

class SynchronizedLambda {
    private static Object object = null;

    public static synchronized void setObject(Object object) {
        SynchronizedLambda.object = object;
    }

    public static void consumeObject(Consumer consumer) {
        consumer.accept(object);
    }
}
