package StreamDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class demo3 {
    public static void main(String[] args) {

        //1
        List<Integer> alist = new ArrayList<>();
        Collections.addAll(alist, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> alist1 = alist.stream().filter(s -> s % 2 == 0).collect(Collectors.toList());
        alist1.forEach(s-> System.out.println(s));

        //2
        List<String> blist = new ArrayList<>();
        Collections.addAll(blist, "zhangsan,23", "lisi,24", "wangwu,25");
        Map<String, Integer> bmap = blist.stream().filter(s -> Integer.parseInt(s.split(",")[1]) >= 24).
                collect(Collectors.toMap(s -> s.split(",")[0],
                        s -> Integer.parseInt(s.split(",")[1])));
        System.out.println(bmap);


    }
}
