package task3;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class App3 {
    public static void main(String[] args) {

        Lock lock = new ReentrantLock();
        for (int i = 0; i < 50; i++) {
            int index = i;
            try {
                lock.lock();
                new Thread(() -> {
                    if (index==9){
                        throw  new RuntimeException();
                    }else {
                        System.out.println(Thread.currentThread().getName() + ": " + index);
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }).start();
            }finally {
                lock.unlock();
            }
        }

    }
}
