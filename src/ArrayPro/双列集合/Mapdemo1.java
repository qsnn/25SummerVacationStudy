package ArrayPro.双列集合;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Mapdemo1 {
    public static void main(String[] args) {
        Map<String,String> map = new HashMap<>();
        map.put("yy","gp");
        map.put("ygf","gl");
        map.put("wsy","ywx");
        map.put("asd","kdh");


        String exchange = map.put("asd","123"); //返回被覆盖的值
        System.out.println(exchange);
        System.out.println(map);

        Set<String> keys = map.keySet();
        Set<Entry<String,String>> entries = map.entrySet();

        //练习1：增强for遍历map
        for (String key : keys) {
            System.out.println(key + " = " + map.get(key));
        }

        //练习2：迭代器
        Iterator<String> iterator = map.keySet().iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next() + " = " + map.get(iterator.next()));
        }

        //练习3：lambda表达式

    }
}
