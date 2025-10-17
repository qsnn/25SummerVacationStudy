package FILE;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SearchFileInComputer {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        String menu = "C:\\";   //"C:\\Users\ywx22\desktop"
        File parent = new File(menu);
        String method = "m4a";
        bfs(parent, method, names);
        System.out.println(names);
    }

    public static void bfs(File parent, String method, List<String> dest){
        File[] files = parent.listFiles();
        if(files == null)   { return; }
        for (File f : files) {
            if(f.isFile()){
                if(f.getName().toLowerCase().endsWith("." + method.toLowerCase())){
                    dest.add(f.getName());
                }
            } else if (f.isDirectory()) {
                bfs(f, method, dest);
            }
        }

    }
}
