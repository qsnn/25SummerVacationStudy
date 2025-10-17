package 爬虫和正则;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class demo2 {
    public static void main(String[] args) {
        String str = "  Java自从95年问世以来，经历了很多版本，目前企业中用的最多的是Java8和Java11，" +
                "因为这两个是长期支持版本，下一个长期支持版本是Java17，相信在未来不久Java17也会逐渐登上历史舞台";

        //需求1：
        //爬取版本号为8，11.17的Java文本，但是只要Java，不显示版本号。
        //Pattern p1 = Pattern.compile("Java(8|11|17)");
        Pattern p1 = Pattern.compile("(?i)Java(?=8|11|17)");    //只获取Java
        Matcher m1 = p1.matcher(str);
        while (m1.find()) {
            System.out.println(m1.group());
        }

        //需求2：
        //爬取版本号为8，11，17的Java文本。正确爬取结果为：Java8 Java11 Java17 Java17
        Pattern p2 = Pattern.compile("(?i)Java(?:8|11|17)");    //都获取

        //需求3：
        //爬取除了版本号为8，11，17的Java文本。
        Pattern p3 = Pattern.compile("(?i)Java(?!8|11|17)");    //都获
    }
}
