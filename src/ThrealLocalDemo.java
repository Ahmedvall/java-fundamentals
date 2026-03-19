public class ThrealLocalDemo {

    // wait() notify() --- Done
    // ThreadLocal -- InheritableThreadLocal
    // ExecutorService



    public static void main(String[] args) {

        ThreadLocal<Object> threadLocal = ThreadLocal.withInitial(() -> "Helllooo");


        Thread t1 = new Thread(() -> {
            System.out.println("before Thread 1: " + threadLocal.get());
            threadLocal.set("Thread 1");
            System.out.println("after Thread 1: " + threadLocal.get());
            threadLocal.remove();
        });

        Thread t2 = new Thread(() -> {
            System.out.println("before Thread 2: " + threadLocal.get());
            threadLocal.set("Thread 2");
            System.out.println("after: Thread 2" + threadLocal.get());
        });

        t1.start();
        sleep(2000);
        t2.start();

    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
