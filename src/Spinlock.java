import java.util.concurrent.atomic.AtomicBoolean;

class SpinLock {
    private final AtomicBoolean lock = new AtomicBoolean(false);

    public void lock() {
        while (!lock.compareAndSet(false, true)) {
            Thread.onSpinWait(); // процессорго сигнал берет
        }
    }

    public void unlock() {
        lock.set(false);
    }

    public static void main(String[] args) {
        SpinLock spinLock = new SpinLock();

        Runnable task = () -> {
            spinLock.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " кулпуну алды");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            } finally {
                spinLock.unlock();
            }
        };

        new Thread(task).start();
        new Thread(task).start();
    }
}
