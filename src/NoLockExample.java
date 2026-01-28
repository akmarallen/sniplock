public class NoLockExample {
    static int counter = 0;

    public static void main(String[] args) throws InterruptedException {
        for (int test = 0; test < 20; test++) {
            counter = 0;

            Runnable task = () -> {
                for (int i = 0; i < 1000; i++) {
                    counter++;
                }
            };

            Thread t1 = new Thread(task);
            Thread t2 = new Thread(task);

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println("Run " + test + " = " + counter);
        }
    }
}
