package FILE;

import java.io.File;

public class demo1 {
    public static void main(String[] args) {
        String str =
                "C:\\Users\\ywx22\\Desktop\\Work\\Java\\day26-集合（Stream流&方法引用）\\笔记\\stream流和方法引用.md";
        File f1 = new File(str);
        System.out.println(f1);


        String parent = "C:\\Users\\ywx22\\Desktop";
        String child = "a.txt";
        File f2 = new File(parent, child);
        System.out.println(f2);

        System.out.println(f1.isDirectory());
        System.out.println(f1.isFile());
        System.out.println(f2.exists());


    }
}
