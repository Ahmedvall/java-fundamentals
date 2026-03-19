package multi_threding.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceMain {

    public static void main(String[] args) {

        ExecutorService service = null;
        try {

            int nCPU = Runtime.getRuntime().availableProcessors();
            service = Executors.newFixedThreadPool(4);

            Runnable r = () -> {
                System.out.println(" :) ");
            };

            // return void
            service.execute(r);

            // in this case we have a runnable witch return void, so we don't care about the return type
            Future<?> future = service.submit(r);
        } finally {
            System.out.println(service);
            if(service != null) service.shutdown();
        }
    }
}
