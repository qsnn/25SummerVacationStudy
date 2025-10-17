package Collectionsdemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class demo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "zhangsan", "lisi", "wangwu", "zhaoliu", "yinqi");
        System.out.println(list);
        Collections.shuffle(list);
        System.out.println(list);
    }
}
