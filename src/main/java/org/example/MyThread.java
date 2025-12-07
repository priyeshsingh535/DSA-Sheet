package org.example;

public class MyThread extends Thread{

    private Counter c1;

    public MyThread(Counter c1)
    {
        this.c1=c1;
    }
    public void run()
    {
        for(int i=0;i<1000;i++)
        {
            c1.increment();
        }
    }

}
