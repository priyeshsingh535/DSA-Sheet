package Corejava;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task implements Runnable{

    private final int taskId;

    Task(int taskId) {
        this.taskId = taskId;
    }


    @Override
    public void run() {
        System.out.println(taskId+" id being executed"+ Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(taskId+" is completed");

    }
}

public class Main {
    public static void main(String[] args) {
        ExecutorService executorService= Executors.newFixedThreadPool(3);
        for(int i=1;i<=5;i++)
        {
            Task task=new Task(i);
            executorService.submit(task);
        }
        executorService.shutdown();
        System.out.println("Executorservice has been shutdown, no task will be accepted now");

    }
}
