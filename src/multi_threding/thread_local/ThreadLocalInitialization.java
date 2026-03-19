package multi_threding.thread_local;

public class ThreadLocalInitialization {

    public static void main(String[] args) {

        Object o = new Object();

        // this thread local will each time create new reference
        ThreadLocal<Object> threadLocal1 = new ThreadLocal<>() {
            @Override
            protected Object initialValue() {
                return new Object();
            }
        };


        // this local thread will always return the same instance of the object initialized in the main thread
        ThreadLocal<Object> threadLocal2 = ThreadLocal.withInitial(() -> {
            return o;
        });

        ThreadLocal<Object> threadLocal3 = new ThreadLocal<>();
        threadLocal3.set(new Object());

        Thread thread1 = new Thread(() -> {
            String threadName = "Thead 1 ThreadLocal";
            System.out.println(threadName + "1 : " + threadLocal1.get());
            System.out.println(threadName + "2 : " + threadLocal2.get());
            System.out.println(threadName + "3 : " + threadLocal3.get());
        });

        Thread thread2 = new Thread(() -> {
            String threadName = "Thead 2 ThreadLocal";
            System.out.println(threadName + "1 : " + threadLocal1.get());
            System.out.println(threadName + "2 : " + threadLocal2.get());
            System.out.println(threadName + "3 : " + threadLocal3.get());
        });

        thread1.start();
        thread2.start();

    }
}
