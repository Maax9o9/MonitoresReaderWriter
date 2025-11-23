import java.util.Random;

public class Reader implements Runnable {

    private final ReadWriteMonitor monitor;
    private final int id;
    private final Random rnd = new Random();

    public Reader(ReadWriteMonitor monitor, int id) {
        this.monitor = monitor;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            while (true) {

                Thread.sleep(500 + rnd.nextInt(1000));

                monitor.startRead(id);
                Thread.sleep(300 + rnd.nextInt(700)); // Leer
                monitor.endRead(id);

                Thread.sleep(200 + rnd.nextInt(800));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
