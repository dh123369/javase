package test;

import java.util.ArrayList;
import java.util.Scanner;

public class Test01 {
    public static void main(String[] args) {
        /*
        键盘录入一些1——100的数字，并添加到集合中，
        直到集合中的总数大于200
        * */
        ArrayList<Integer> list = new ArrayList<>();
        Scanner r = new Scanner(System.in);

        while (true){
            String s = r.nextLine();
            int i = Integer.parseInt(s);
            if(i>100||i<1){
                System.out.println("请重新输入");
            }
            list.add(i);
            int sum = getsum(list);
            if(sum>200){
                break;
            }


        }
    }

    private static int getsum(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++){
            sum = sum + list.get(i);
        }
        return sum;
    }
}
