package IO;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class demo1 {
    //"C:\\Users\\ywx22\\Desktop\\影音\\atmos.txt"
    public static void main(String[] args) throws IOException {
        String path = "C:\\Users\\ywx22\\Desktop\\影音\\atmos.txt";
        File f = new File(path);
        FileInputStream fi = new FileInputStream(f);

        fi.close();
    }

}
