package 爬虫和正则;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class hw1 {
    public static void main(String[] args) {
        // 来黑马程序员学习Java
        // 手机号:18512516758，18512508907
        // 或者联系邮箱:boniu@itcast.cn
        // 座机电话:01036517895，010-98951256
        // 邮箱:bozai@itcast.cn
        // 热线电话:400-618-9090 ，400-618-4000，4006184000，4006189090
        String text = "来黑马程序员学习Java" +
                "手机号:18512516758，18512508907" +
                "或者联系邮箱:boniu@itcast.cn" +
                "座机电话:01036517895，010-98951256" +
                "邮箱:bozai@itcast.cn" +
                "热线电话:400-618-9090 ，400-618-4000，4006184000，4006189090";
        Pattern phoneP = Pattern.compile("1[3-9]\\d{9}");
        Pattern mailP = Pattern.compile("\\w+@[\\w&&[^-]]{2,6}(\\.[a-zA-Z]{2,3}){1,2}");
        Pattern phoneP2 = Pattern.compile("0\\d{2,3}-?[1-9]\\d{4,9}");
        Pattern phoneP3 = Pattern.compile("400-?[1-9]\\d{2}-?[1-9]\\d{3}");
        Pattern id = Pattern.compile("[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])\\d{3}[\\dxX]");

        Matcher phoneM = phoneP.matcher(text);
        Matcher mailM = mailP.matcher(text);
        Matcher phoneM2 = phoneP2.matcher(text);
        Matcher phoneM3 = phoneP3.matcher(text);

        System.out.println("手机号：");
        while(phoneM.find()) {
            System.out.println(phoneM.group());
        }
        System.out.println("邮箱：");
        while(mailM.find()) {
            System.out.println(mailM.group());
        }
        System.out.println("座机电话：");
        while(phoneM2.find()) {
            System.out.println(phoneM2.group());
        }
        System.out.println("热线电话：");
        while(phoneM3.find()) {
            System.out.println(phoneM3.group());
        }
    }
}
