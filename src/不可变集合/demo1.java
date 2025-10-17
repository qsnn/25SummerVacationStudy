package 不可变集合;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
//.of()
public class demo1 {
    public static void main(String[] args) {
        List<String> list = List.of("zhangsan", "lisi", "wangwu");

//        System.out.println(list.get(0));

//        System.out.println(list.get(1));

        for (String s : list) {
            System.out.println(s);
        }

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        Map<String, String> map = Map.of("adfa","adwad", "fwqefweq", "fqewf");
    }
}
