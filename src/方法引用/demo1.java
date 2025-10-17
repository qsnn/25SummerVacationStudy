package 方法引用;

import java.util.Arrays;
import java.util.Comparator;

public class demo1 {
    public static void main(String[] args) {

        //倒序排列
        Integer[] arr = {3, 5, 4, 1, 6, 2};

        //匿名内部类
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });

        System.out.println(Arrays.toString(arr));

        //lambda(函数式接口可用lambda表达式简化)
//        Arrays.sort(arr, (Integer o1, Integer o2)->{
//            return o2 - o1;
//        });

        Arrays.sort(arr, (o1, o2)-> o2 - o1);
        System.out.println(Arrays.toString(arr));

        //方法引用
        //1.引用处必须是函数式接口
        //2.被引用的方法必须存在
        //3.被引用方法形参必须和返回值需要的形参保持一致
        Arrays.sort(arr, demo1::substraction);
        System.out.println(Arrays.toString(arr));
    }

    public static int substraction(int num1, int num2){
        return num2 - num1;
    }
}
