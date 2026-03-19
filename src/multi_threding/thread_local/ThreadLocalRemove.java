package multi_threding.thread_local;

public class ThreadLocalRemove {

    public static void main(String[] args) {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();

        Thread thread1 = new Thread(() -> {
            threadLocal.set("Thread 1");
            System.out.println("Thread 1 value after set() : " +threadLocal.get());

            threadLocal.remove();
            System.out.println("Thread 1 value after remove() : " + threadLocal.get());

        });

        Thread thread2 = new Thread(() -> {
            threadLocal.set("Thread 2");
            System.out.println("Thread 2 value after set() : " +threadLocal.get());

            threadLocal.remove();
            System.out.println("Thread 2 value after remove() : " + threadLocal.get());

        });

        Thread thread3 = new Thread(() -> {
            threadLocal.set("Thread 3");
            System.out.println("Thread 3 value after set() : " +threadLocal.get());

            threadLocal.remove();
            System.out.println("Thread 3 value after remove() : " + threadLocal.get());

        });

        thread1.start();
        thread2.start();
        thread3.start();
    }

}
