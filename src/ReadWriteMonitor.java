public class ReadWriteMonitor {

    private int readers = 0;
    private int writeRequests = 0;
    private boolean writing = false;

    public synchronized void startRead(int id) throws InterruptedException {
        while (writing || writeRequests > 0) {
            wait();
        }
        readers++;
        System.out.println("Lector " + id + " entra. Lectores activos: " + readers);
    }

    public synchronized void endRead(int id) {
        readers--;
        System.out.println("Lector " + id + " sale. Lectores activos: " + readers);

        if (readers == 0) {
            notifyAll();
        }
    }

    public synchronized void startWrite(int id) throws InterruptedException {
        writeRequests++;
        while (readers > 0 || writing) {
            wait();
        }
        writeRequests--;
        writing = true;
        System.out.println("Escritor " + id + " entra.");
    }

    public synchronized void endWrite(int id) {
        writing = false;
        System.out.println("Escritor " + id + " sale.");
        notifyAll();
    }
}
