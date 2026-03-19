package multi_threding.thread_local;

public class InheritableThreadLocalExample {
    public static void main(String[] args) {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();
        InheritableThreadLocal<String> inheritableThreadLocal = new InheritableThreadLocal<>();

        Thread th1 = new Thread(() -> {

            System.out.println("-------- Main Thread 1 ----------");
            threadLocal.set("Main Thread 1 - threadLocal");
            inheritableThreadLocal.set("Main Thread 1 - inheritableThreadLocal");
            System.out.println(threadLocal.get());
            System.out.println(inheritableThreadLocal.get());

            Thread childThread = new Thread(() -> {
                System.out.println("-------- Child Thread 1 ----------");
                System.out.println(threadLocal.get());
                System.out.println(inheritableThreadLocal.get());
            });

            childThread.start();
        });

        th1.start();

        Thread th2 = new Thread(() -> {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("-------- Main Thread 2 ----------");
            System.out.println(threadLocal.get());
            System.out.println(inheritableThreadLocal.get());

        });

        th2.start();

    }
}
