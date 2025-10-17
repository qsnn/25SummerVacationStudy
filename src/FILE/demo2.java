package FILE;

import java.io.File;
import java.io.IOException;

public class demo2 {
    public static void main(String[] args) throws IOException {
        String desktop = "C:\\Users\\ywx22\\Desktop";
        File f1 = new File(desktop + "\\a.txt");
        boolean b = f1.createNewFile();
        System.out.println(b);

        File dict = new File("C:\\Users\\ywx22\\Desktop\\aaa");
        boolean b1 = dict.mkdir();  //多级目录则加s
        System.out.println(b1);
    }
}
