package 方法引用;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class test {
    public static void main(String[] args) {
        //练习1
        List<String> strlist = new ArrayList<>();
        Collections.addAll(strlist, "zhangsan,23", "lisi,24", "wangwu,25");
        Student[] arr = strlist.stream().map(Student::new).toArray(Student[]::new);
        for (int i = 0; i < arr.length; i++) {
            System.out.println((arr[i].getName() + ":" + arr[i].getAge()));
        }
        System.out.println();


        //练习2
        List<Student> stdlist = new ArrayList<>();
        Collections.addAll(stdlist, new Student("zhangsan,23"), new Student("lisi,24"), new Student("wangwu,25"));
        String[] namelist = stdlist.stream().map(Student::getName).toArray(String[]::new);
        for (int i = 0; i < namelist.length; i++) {
            System.out.println(namelist[i]);
        }

        //练习3
        String[] strarr = stdlist.stream().map(Student::toString).toArray(String[]::new);
        for (int i = 0; i < strarr.length; i++) {
            System.out.println(strarr[i]);
        }
    }
}
