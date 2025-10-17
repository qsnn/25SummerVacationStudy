package 不可变集合;

import java.util.Map;
import java.util.Set;

public class demo3 {
    public static void main(String[] args) {
        Map<Integer, String> map = Map.of(1, "a", 2, "b");

        Set<Integer> keys = map.keySet();
        for (Integer key : keys) {
            System.out.println(key + ": " + map.get(key));
        }

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
