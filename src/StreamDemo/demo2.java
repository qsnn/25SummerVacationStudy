package StreamDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class demo2 {
    public static void main(String[] args) {

        //单列集合
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "zhangsan", "lisi", "wangwu");

        //写法1
        Stream<String> stream1 = list.stream();
        stream1.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        //写法2
        list.stream().forEach(s-> System.out.println(s));


        //双列集合不能直接创建，得用keyset或entryset
        HashMap<String, Integer> hm = new HashMap<>();

        hm.put("aaa", 1);
        hm.put("bbb", 2);
        hm.put("ccc", 3);
        hm.put("ddd", 4);

        hm.keySet().stream().forEach(s-> System.out.println(s));
        hm.entrySet().stream().forEach(s-> System.out.println(s));


        //零散元素(of传引用数据类型的数组能正常运行， 传基本数据类型的数组不能正常运行)
        Stream.of("aaa", "bbb", "ccc", "ddd", "eee")
                .skip(2)    //跳过前面2个
                .limit(2)   //去前面两个
                .forEach(s -> System.out.println(s));

        Stream.of("aaa", "bbb", "ccc", "ddd", "eee", "aaa")
                .distinct() //去重，利用hashset
                .forEach(s -> System.out.println(s));

        //Stream.concat(第一个流， 第二个流)

    }
}
