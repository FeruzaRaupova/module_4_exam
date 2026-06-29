package task1;

public class App1 {
    public static void main(String[] args) throws InterruptedException {

        RaceCondition condition = new RaceCondition();

        Runnable task = () -> {
            for (int i = 0; i < 5000; i++) {
                condition.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(condition.getCount());
    }
}
