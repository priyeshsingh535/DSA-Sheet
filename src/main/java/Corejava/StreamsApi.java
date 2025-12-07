package Corejava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsApi {
    public static void main(String[] args) {
        List<List<Integer>> list=Arrays.asList(
                Arrays.asList(1,2,33,4,5,5,6,7,8,9,10),
                Arrays.asList(2,3,4,5,5,6,6,7),
                Arrays.asList(2,3,4,5,5,6,6,6,5,4,4,4));

      int sum = list.stream().flatMap(el -> el.stream())
                        .mapToInt(Integer::intValue)
                                .sum();
        System.out.println(sum);

        //filter out the even elements
//        int sum = list.stream()
//                .distinct()
//                .filter(el -> el % 2 == 0)
//                .map(el -> el / 2)
//                .sorted()
//                .mapToInt(Integer::intValue)
//                .sum();
//        System.out.println(sum);
        //divide each number by 2
        //print sum
    }
}
