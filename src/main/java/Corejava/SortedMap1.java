package Corejava;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMap1 {
    public static void main(String[] args) {
        SortedMap<String,Integer> map=new TreeMap<>();
        map.put("Priyesh",91);
        map.put("Nitu",99);
        map.put("Ashok",90);
        map.put("Ashish",92);

        System.out.println(map);
        System.out.println(map.headMap("Priyesh"));//exclusive
        System.out.println(map.tailMap("Ashok"));
        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
    }
}
