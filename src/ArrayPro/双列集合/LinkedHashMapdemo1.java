package ArrayPro.双列集合;

import java.util.LinkedHashMap;

public class LinkedHashMapdemo1 {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

        lhm.put("a",123);
        lhm.put("b",456);
        lhm.put("c",789);
        lhm.put("a",890);

        System.out.println(lhm);
    }
}
