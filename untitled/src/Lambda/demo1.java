package Lambda;

import java.util.Arrays;

public class demo1 {
    public static void main(String[] args) {
        String[] arr = {"a","aaa","aaaaa","aaaaaaaa","sadad"};
        //匿名内部类
//        Arrays.sort(arr,new Comparator<String>() {
//            @Override
//            public int compare(String o1, String o2) {
//                return o1.length()-o2.length();
//            }
//        });
        //lambda 完整格式
        Arrays.sort(arr,(String o1, String o2) ->{
                return o1.length()-o2.length();
            }
        );

        //lambda 简写格式
        //小括号：数据类型可以省略，如果参数只有一个，小括号也可以省略
        //大括号：如果方法体只有一行，return、分号、大括号都可以省略
        Arrays.sort(arr,( o1,  o2) -> o1.length()-o2.length());

        System.out.println(Arrays.toString(arr));
    }
}
