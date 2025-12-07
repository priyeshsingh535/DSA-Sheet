package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Test {
    public static void main(String[] args) throws InterruptedException {
        Counter c1=new Counter();

        MyThread t1=new MyThread(c1);
        MyThread t2=new MyThread(c1);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(c1.getCount());

    }
}