package multi_threding.custom_stop;

// We can use the stop() inside Thread to stop a thread but this methode is deprecated
// for this example we will try to implement our custom stop thread
public class StoppableThread {

    public static class StoppableRunnable implements Runnable {

        private boolean stopRequested = false;

        public synchronized void requestStop() {
            this.stopRequested = true;
        }

        public synchronized boolean isStopRequested() {
            return this.stopRequested;
        }

        public static void sleep (long millis) {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException exception) {
                exception.printStackTrace();
            }
        }

        @Override
        public void run() {
            System.out.println("StoppableRunnable Running....");
            while ( !isStopRequested() ) {
                sleep(1000);
                System.out.println("task Done");
            }
            System.out.println("StoppableRunnable Stopped....");
        }
    }


    public static void main(String[] args) {
        StoppableRunnable runnable = new StoppableRunnable();
        Thread thread = new Thread(runnable, "MyStoppableThread");
        thread.start();

        StoppableRunnable.sleep(5000);

        runnable.requestStop();

    }
}
