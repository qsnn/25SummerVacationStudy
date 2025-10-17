package 不可变集合;

import java.util.Iterator;
import java.util.Set;

public class demo2 {
    public static void main(String[] args) {

        //set参数要唯一
        Set<String> set = Set.of("zhangsan", "lisi", "wangwu");

        for (String s : set) {
            System.out.println(s);
        }

        Iterator<String> i = set.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }
    }
}
