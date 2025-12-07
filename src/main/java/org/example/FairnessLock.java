package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairnessLock {

    private final Lock lock=new ReentrantLock(true);

    public void accessResource()
    {
        lock.lock();
        try
        {
            System.out.println(Thread.currentThread().getName()+" Acquired the lock");
            Thread.sleep(1000);
        }
        catch (Exception e)
        {
            Thread.currentThread().interrupt();
        }
        finally {
            System.out.println(Thread.currentThread().getName()+" Released the lock");
            lock.unlock();

        }
    }
}
