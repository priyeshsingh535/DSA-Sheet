package collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Hashmap {
    public static void main(String[] args) {
        Map<String, Integer> map=new HashMap<>();
        map.put("Priyesh",98);
        map.put("Ashish",99);
        map.put("Prince",89);
        System.out.println(map);

//        for(Map.Entry<String, Integer> entry:map.entrySet())
//        {
//            System.out.println(entry.getKey());
//            System.out.println(entry.getValue());
//        }
        List<Map.Entry<String, Integer>> collect = map.entrySet()
                .stream().filter(entry -> entry.getValue() > 90)
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
