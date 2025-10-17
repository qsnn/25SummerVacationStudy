package ArrayPro.双列集合;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class HashMapdemo1 {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);
        Student s4 = new Student("wangwu", 25);

        HashMap<Student, String> hm =  new HashMap<>();

        hm.put(s1, "江苏");
        hm.put(s2, "浙江");
        hm.put(s3, "福建");
        hm.put(s4, "山东");

        Set<Student> keys = hm.keySet();
        for (Student key : keys) {
            String value = hm.get(key);
            System.out.println(key + ":" + value);
        }


        System.out.println("-------------------");


        Set<Map.Entry<Student, String>> entries = hm.entrySet();
        for (Map.Entry<Student, String> entry : entries) {
            Student key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + ":" + value);
        }

        System.out.println("---------------------");


        hm.forEach(new BiConsumer<Student, String>() {
            @Override
            public void accept(Student student, String value) {
                System.out.println(student + ":" + value);
            }
        });

        System.out.println("---------------------");


        //简写
        hm.forEach((student, value) -> System.out.println(student + ":" + value));
    }
}
