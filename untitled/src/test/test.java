package test;

import java.util.Random;

/// /////// 随机数组
public class test {
    public static void main(String[] args) {
        //定义一个一维数组
        int[] tempArr ={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //打乱数组
        Random r = new Random();
        for (int i = 0; i < tempArr.length; i++) {
            //随机生成一个索引
            int index = r.nextInt(tempArr.length);
            //与随机索引交换数据
            int temp = tempArr[i];
            tempArr[i] = tempArr[index];
            tempArr[index] = temp;
        }
        //遍历数组
        for (int i = 0; i < tempArr.length; i++) {
            System.out.print(tempArr[i] + " ");
        }
        System.out.println();

        //创建一个二维数组
        int[][] data = new int[4][4];
        //方法一
        //将打乱的一维数组添加到二维数组中
//        for (int i = 0; i < tempArr.length; i++) {
//            data[i/4][i%4] = tempArr[i];
//        }
        //方法二
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = tempArr[i*4 + j];
            }
        }

        //遍历二维数组
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++){
                System.out.print(data[i][j] + " ");
            }
            System.out.println();
        }
    }


}
