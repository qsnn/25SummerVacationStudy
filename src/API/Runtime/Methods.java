package API.Runtime;

import java.io.IOException;

public class Methods {
    //虚拟机当前运行环境
    public static void main(String[] args) throws IOException {
        Runtime rt = Runtime.getRuntime();
        System.out.println(rt.availableProcessors());   //获取CPU线程数
        System.out.println(rt.maxMemory() /1024 /1024); //JVM能从系统获取的总内存大小（单位byte）
        System.out.println(rt.totalMemory());   //已经获取的大小
        System.out.println(Runtime.getRuntime().freeMemory());    //剩余的大小


        rt.exec("notepad");

        rt.exec("shutdown -s"); //一分钟后关机

        rt.exec("shutdown -s -t 60");  //指定时间关机（秒）

        rt.exec("shutdown -a"); //取消关机

        rt.exec("shutdown -r"); //重启

    }
}
