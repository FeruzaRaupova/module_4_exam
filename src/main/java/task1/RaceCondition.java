package task1;

import lombok.Getter;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RaceCondition {

    @Getter
    private int count;
    Lock lock = new ReentrantLock();

    public void increment(){

        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }

    }


}
