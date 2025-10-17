package 爬虫和正则;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class hw2 {
    public static void main(String[] args) {
        System.out.println(checkQQ("7293572225"));

        Pattern p = Pattern.compile("[1-9]\\d{5,19}");
        Matcher m = p.matcher("7293572225");
        System.out.println(m.find());

        System.out.println("7293572225".matches("[1-9]\\d{5,19}"));

    }
    public static boolean checkQQ(String QQ){
        if(QQ.length() < 6 ||QQ.length() > 20){
            return false;
        }
        if(QQ.charAt(0) == 0){
            return false;
        }
        for(int i = 0; i < QQ.length(); i++){
            if(QQ.charAt(i) < '0'||QQ.charAt(i) > '9'){
                return false;
            }
        }
        return true;
    }
}
