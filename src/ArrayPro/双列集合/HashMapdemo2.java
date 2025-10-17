package ArrayPro.双列集合;

import java.util.*;

public class HashMapdemo2 {
    public static void main(String[] args) {
        //80个人，ABCD四个景点，统计人数

        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        Random r = new Random();
        for (int i = 0; i < 80; i++) {
            char place = (char) (r.nextInt(4) + 'A');
            if (map.containsKey(place)) {
                map.put(place, map.get(place) + 1);
            } else {
                map.put(place, 1);
            }
        }
        System.out.println(map);

        //求最大值

        int max = 0;
        Set<Map.Entry<Character, Integer>> entries = map.entrySet();
        for (Map.Entry<Character, Integer> entry : entries) {
            int count = entry.getValue();
            if (count > max) {
                max = count;
            }
        }
        System.out.println(max);

        for (Map.Entry<Character, Integer> entry : entries) {
            if (entry.getValue() == max) {
                System.out.println(entry.getKey());
            }
        }
    }
}