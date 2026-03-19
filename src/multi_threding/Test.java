package multi_threding;

public class Test {

    public static void main(String[] args) throws InterruptedException {


        System.out.println("availableProcessors: " + Runtime.getRuntime().availableProcessors());


        Thread thread = new Thread(new MyThread(2, 5));
        //thread.setDaemon(true);
        thread.start();

        MyThread.sleep(3000);

        thread.join();
        System.out.println("Main Done!");

    }

}


class MyThread implements Runnable {
    int a = 0, b = 0;
    public MyThread(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public void run() {
        for (int i=0; i<10; i++) {
            System.out.println(Thread.currentThread().getName() +" : "+ (a+b));
            sleep(1000);
        }
    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
