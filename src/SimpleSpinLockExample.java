import java.util.concurrent.atomic.AtomicBoolean;

public class SimpleSpinLockExample {

    static int counter = 0; // Жалпы эсептегич
    static AtomicBoolean lock = new AtomicBoolean(false); // Спинлок

    public static void main(String[] args) throws InterruptedException {

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                // Спин-блокировка
//                while (!lock.compareAndSet(false, true)) {
//                    Thread.onSpinWait(); // CPU-га ишара
//                }

                // Критикалык секция
                counter++;

                // Бошотуу
                lock.set(false);
            }
        };

        // Эки агым
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Жыйынтык: " + counter);
    }
}
