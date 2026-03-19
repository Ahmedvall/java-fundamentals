public class InheritableThreadLocalDemo {


    public static void main(String[] args) {
        InheritableThreadLocal<Object> inheritableThreadLocal = new InheritableThreadLocal<>();

        Thread t1 = new Thread(() -> {
            inheritableThreadLocal.set("Thread 1");

            Thread child = new Thread(() -> {
                System.out.println("child Thread 1: " + inheritableThreadLocal.get());
                inheritableThreadLocal.set("child 1");
            });
            child.start();

            sleep(1000);

            System.out.println("Thread 1: " + inheritableThreadLocal.get());

        });

        Thread t2 = new Thread(() -> {
            System.out.println("before Thread 2 : " + inheritableThreadLocal.get());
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
