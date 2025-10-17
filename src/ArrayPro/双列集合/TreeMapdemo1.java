package ArrayPro.双列集合;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapdemo1 {
    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>(new Comparator<Integer>() {

            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1; //降序
            }
        });

        tm.put(1, "粤利粤");
        tm.put(2, "康帅傅");
        tm.put(3, "九个核桃");
        tm.put(4, "雷碧");
        tm.put(5, "可恰可乐");

        System.out.println(tm);
    }
}
