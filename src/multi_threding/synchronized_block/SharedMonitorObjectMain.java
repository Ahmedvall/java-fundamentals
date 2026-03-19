package multi_threding.synchronized_block;

public class SharedMonitorObjectMain {

    public static void main(String[] args) {
        Object monitorObject = new Object();
        SharedMonitorObject sharedMonitorObject = new SharedMonitorObject(monitorObject);

        Runnable r1 = () -> {
            sharedMonitorObject.incCounter();
        };

        Thread thread1 = new Thread(r1);
        Thread thread2 = new Thread(r1);
        thread1.start();
        thread2.start();
    }
}

class SharedMonitorObject {
    private Object monitor = null;
    private int counter = 0;

    public SharedMonitorObject(Object monitor) {
        if (monitor == null) throw new IllegalArgumentException("monitor object can not be NULL");

        this.monitor = monitor;
    }

    public void incCounter() {
        synchronized (monitor) {
            this.counter++;
        }
    }
}
