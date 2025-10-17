package 方法引用;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

public class demo2 {
    public static void main(String[] args) {
        ArrayList<String> list= new ArrayList<>();
        Collections.addAll(list, "1", "2", "3", "4", "5");

        ArrayList<Integer> list2;
        list2 = new ArrayList<>(list.stream().map(Integer::parseInt).collect(Collectors.toList()));
        System.out.println(list2);
        String u = "sss";
        u.toUpperCase();
    }
}
