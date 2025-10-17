package API.Math;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {

        //判断质数
        System.out.println(isPrime(6331));

    }
    public static boolean isPrime(int num)
    {
        for (int i = 2; i <= Math.sqrt(num); i++)
        {
            if(num % i == 0)
            {
                return false;
            }
        }
        return true;
    }
}

