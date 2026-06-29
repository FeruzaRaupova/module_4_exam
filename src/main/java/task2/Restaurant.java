package task2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Restaurant {

    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();
    private boolean dish = false;

    public void producer(String cook){
        try {
            lock.lock();
            while (dish != false) {
                condition.await();
            }
            dish = true;
            System.out.println("Ovqat Tayyor " + cook + "!!!");
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public void consumer(){

        try {
            lock.lock();
            while (dish == false) {
                condition.await();
            }
            dish = false;
            System.out.println("Ovqat olindi!!!");
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

}



