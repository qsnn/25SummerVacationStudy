package ArrayPro.双列集合;

import java.util.TreeMap;

public class TreeMapdemo2 {
    public static void main(String[] args) {
        TreeMap<Student, String> tm = new TreeMap<>();

        tm.put(new Student("zhangsan", 23), "jiangsu");
        tm.put(new Student("lisi", 24), "tianjin");
        tm.put(new Student("wangwu", 25), "beijin");
        System.out.println(tm);
    }
}
