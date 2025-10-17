package FILE;

import java.io.File;
import java.util.Arrays;

public class demo3 {
    public static void main(String[] args) {
        File dk = new File("C:\\Users\\ywx22\\desktop");
        String[] arr = dk.list();
        for (String s : arr) {
            System.out.println(s);
        }

        //筛选器
        String[] arr2 = dk.list((dir, name)->new File(dir, name).isDirectory());
        System.out.println(Arrays.toString(arr2));

        File[] arr3 = dk.listFiles((dir, name)->new File(dir, name).isDirectory());
        System.out.println(arr3[0].getName());

    }
}
