//package org.example;//package org.example;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Collectors;
//
//
//
//public class Main {
//    public static void main(String[] args) {
//
//
//
//        BankAccount bankAccount=new BankAccount();
//        FairnessLock fairnessLock=new FairnessLock();
//
//        Runnable task=new Runnable() {
//            @Override
//            public void run() {
//                fairnessLock.accessResource();
//            }
//        };
//
//        Thread t1=new Thread(task, "Thread A");
//        Thread t2=new Thread(task, "Thread B");
//        Thread t3=new Thread(task, "Thread c");
//
//        t1.start();
//        t2.start();
//        t3.start();
//
//        Runnable task=new Runnable() {
//            @Override
//            public void run() {
//                try {
//                    bankAccount.withdraw(50);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//
//            }
//        };
//
//        Thread t1=new Thread(task,"Thread 1");
//        Thread t2=new Thread(task, "Thread 2");
//
//        t1.start();
//        t2.start();
//
//    }
//}
//
