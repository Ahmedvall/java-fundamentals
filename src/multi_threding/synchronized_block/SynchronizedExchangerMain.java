package multi_threding.synchronized_block;

public class SynchronizedExchangerMain {

    public static void main(String[] args) {
        SynchronizedExchanger synchronizedExchanger
                = new SynchronizedExchanger();

        Runnable runnable1 = () -> {
            for (int i=0; i<100000; i++) {
                synchronizedExchanger.setObject("" + i);
            }
        };

        Runnable runnable2 = () -> {
            for (int i=0; i<100000; i++) {
                System.out.println(synchronizedExchanger.getObject());;
            }
        };

        Thread thread = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);
        thread.start();
        thread2.start();

    }
}


class SynchronizedExchanger {
    Object object = null;
    static Object objectStatic = null;

    public synchronized void setObject(Object object) {
        this.object = object;
    }

    public synchronized Object getObject() {
        return object;
    }

    public void setObj(Object object) {
        synchronized (this) {
            this.object = object;
        }
    }

    // when the methode static we should refer to the class as a monitor object (not the instance 'this')
    public static Object setO() {
        synchronized (SynchronizedExchanger.class) {
            return objectStatic;
        }
    }
}
