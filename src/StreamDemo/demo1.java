package StreamDemo;

import java.util.ArrayList;

public class demo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("zhangsan");
        list.add("lisi");
        list.add("wangwu");
        list.add("zhaoliu");
        list.add("qianqi");

        ArrayList<String> list2 = new ArrayList<>();

        for (String s : list) {
            if(s.charAt(0) == 'z'){
                list2.add(s);
            }
        }

        System.out.println(list2);

        list.stream().filter(name->name.startsWith("z")).filter(name->name.length() == 7).forEach(name-> System.out.println(name));
    }
}
