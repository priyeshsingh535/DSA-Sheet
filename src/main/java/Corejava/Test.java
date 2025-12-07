package Corejava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test implements Runnable{
    @Override
    public void run() {
        synchronized (this)
        {
            for(int i=0;i<100;i++)
            {
                System.out.print(i+" ");
            }
        }

    }

    public static void main(String[] args) throws InterruptedException {
        Test obj=new Test();
        Thread t1=new Thread(obj);
        Thread t2=new Thread(obj);

        t1.start();
        t2.start();








//        Counter c1=new Counter();
//        Thread t1=new Thread(()->{
//            for(int i=0;i<1000;i++)
//            {
//                c1.increment();
//            }
//        });
//        Thread t2=new Thread(()->{
//            for(int i=0;i<1000;i++)
//            {
//                c1.increment();
//            }
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(c1.getCount());


//        List<Student> list=new ArrayList<>();
//        list.add(new Student(2,"Nitu",20));
//        list.add(new Student(1,"Priyesh",22));
//        list.add(new Student(4,"Prince",23));
//
////        Collections.sort(list);
////        System.out.println(list);
//
//        Collections.sort(list, new IdComparator());
//        System.out.println(list);
//
//        Collections.sort(list,new AgeComparator());
//        System.out.println(list);
    }
}
