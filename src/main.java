public class main {
    public static void main(String[] args) {
        ReadWriteMonitor monitor = new ReadWriteMonitor();

        for (int i = 1; i <= 4; i++) {
            new Thread(new Reader(monitor, i)).start();
        }

        for (int i = 1; i <= 2; i++) {
            new Thread(new Writer(monitor, i)).start();
        }
    }
}
