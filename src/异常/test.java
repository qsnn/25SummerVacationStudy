package 异常;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        String name, age;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入姓名：");
        name = sc.next();
        System.out.println("请输入年龄：");
        age = sc.next();
        try {
            Friend f = new Friend(name, age);
        }catch(RuntimeException e){

        }
    }
}
