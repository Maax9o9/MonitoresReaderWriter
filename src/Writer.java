import java.util.Random;

public class Writer implements Runnable {

    private final ReadWriteMonitor monitor;
    private final int id;
    private final Random rnd = new Random();

    public Writer(ReadWriteMonitor monitor, int id) {
        this.monitor = monitor;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            while (true) {

                Thread.sleep(1000 + rnd.nextInt(2000));

                monitor.startWrite(id);
                Thread.sleep(500 + rnd.nextInt(1000)); // Escribir
                monitor.endWrite(id);

                Thread.sleep(500 + rnd.nextInt(1500));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
