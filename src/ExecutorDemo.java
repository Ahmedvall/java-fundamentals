import java.util.concurrent.*;

public class ExecutorDemo {


    public static void main(String[] args) {
        ExecutorService service =
                Executors.newFixedThreadPool(10);


        Runnable r = () -> {
            System.out.println(":)");
        };

        Callable<String> c = () -> {
            System.out.println(":)");
            return "Hello!";
        };

        service.execute(r);
        service.execute(r);
        service.submit(r);
        Future<String> f = service.submit(c);

        System.out.println(service);
        try {
            System.out.println(f.get());;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        service.shutdown();
    }

    //T2
//    synchronized (a) {
//        //T1
//        synchronized (b) {
//
//        }
//    }

//    synchronized (b) {
//        //T3
//        synchronized (a) {
//
//        }
//    }
}
