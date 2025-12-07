package java8;
import CustomSorting.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FunctionalInterface {
    public static void main(String[] args) {
//       List<Employee>employees=new ArrayList<>();
//       employees.add(new Employee(22,30000));
//       employees.add(new Employee(23,40000));
//       employees.add(new Employee(25,50000));
//       employees.add(new Employee(24,60000));
//
//       //print the employee whose salary is greater than 30000
//        List<Employee>ans=employees.stream()
//                .filter(el->el.salary>30000)
//                .collect(Collectors.toList());
//
//        System.out.println(ans);




        List<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(40);
//        find out all the even number and print.
        List<Integer>ans=list.stream().distinct()
                .skip(1)
                .collect(Collectors.toList());
        System.out.println(ans);



        //divide each number by 2 and then filter out even numbers and collect the result
//        List<Integer>ans=list.stream()
//                .map(el->el/2)
//                .filter(el->el%2==0)
//                .collect(Collectors.toList());
//        System.out.println(ans);

    }
}
