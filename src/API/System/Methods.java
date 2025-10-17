package API.System;

public class Methods {
    public static void main(String[] args) {

        long start = System.currentTimeMillis();
        System.out.println(start); //返回当前系统时间毫秒值：时间原点1970.1.1

        //System.arraycopy(数据源数组，起始索引，目的地数组，起始索引，拷贝个数) 数组拷贝

        int[] arr = {1, 2, 3};
        int[] arr2 = new int[arr.length];
        System.arraycopy(arr, 0, arr2, 0, arr.length);
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

        System.exit(0); //退出虚拟机
    }
}
