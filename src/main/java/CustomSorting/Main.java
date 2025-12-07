package CustomSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> list=new ArrayList<>();
        list.add(new Student("Nitu",24));
        list.add(new Student("Priyesh",21));
        list.add(new Student("Bestie",21));

        list.forEach(System.out::println);
        Collections.sort(list,new nameComparator());
        System.out.println("-----------------------");
        list.forEach(System.out::println);
        System.out.println("-------------sort age-----");

        Collections.sort(list,new ageComparator());
        list.forEach(System.out::println);
    }
}
