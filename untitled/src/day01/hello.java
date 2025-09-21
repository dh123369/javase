package day01;

import java.util.Random;
import java.util.Scanner;

public class hello {
    public static void main(String[] args) {
        System.out.println("Hello world");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数");
//        int num = sc.nextInt();

        int[] arr = new int[10]; //动态数组
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; //静态数组

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        Random r = new Random();
        int a = r.nextInt(10); //随机数(0~9）
        System.out.println(a);
    }
}

