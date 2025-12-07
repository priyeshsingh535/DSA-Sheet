package org.example;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private final Lock lock=new ReentrantLock();
    private int balance = 100;
    public void withdraw(int amount) throws InterruptedException {
        lock.lock();
        System.out.println(Thread.currentThread().getName()+" Attempting to withdraw"+ amount);
        try{
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS))
            {
                if(balance>=amount)
                {
                    try{
                        System.out.println(Thread.currentThread().getName()+" Proceeding with withdraw");
                        Thread.sleep(10000);

                        balance-=amount;
                        System.out.println(Thread.currentThread().getName()+"Completed withdrawl, Remaining balance"+ balance);
                    }
                    catch (Exception e){
                        Thread.currentThread().interrupt();
                    }
                    finally {
                        lock.unlock();
                    }
                }
                else {
                    System.out.println(Thread.currentThread().getName()+" Insufficient balance");
                }

            }
            else {
                System.out.println(Thread.currentThread().getName()+" Couldn't acquire the lock, will try later");
            }
        }
        catch (Exception e)
        {
            Thread.currentThread().interrupt();
        }
    }

}
