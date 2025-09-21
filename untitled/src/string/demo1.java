package string;

import java.util.StringJoiner;

public class demo1 {
    public static void main(String[] args) {
        String s1 = "hello";
//        空参构造：可以获取一个空白的字符串对象
        String s2 = new String();

//      比较字符串
        String s3 = "hello";
        boolean result =s1.equals(s3);   //判断字符串是不是相等，
        boolean result1 = s1.equalsIgnoreCase(s3);  //判断字符串是不是相等,忽略大小写
        System.out.println(result);

        char c = s1.charAt(0);//获取指定索引位置的字符,获得字符串某一位的字

        //字符串截取
        String phone = "15435678514";
        String substring = phone.substring(0, 6);  //截取字符串,左闭右开
        String substring1 = phone.substring(7);  //截取字符串,从指定索引开始截取到末尾

        //敏感词替换
        String s4 = "怀化学院真好啊，cs,tmd";
        String[] arr = {"cs","tmd","怀化"}; //敏感词库
        for (int i = 0; i < arr.length; i++) {
            s4 = s4.replace(arr[i],"*");
        }
        System.out.println(s4);

        //字符串容器 StringBuilder
        //使用场景：1、字符串的拼接
        //        2、字符串的反转
        StringBuilder sb = new StringBuilder("abc"); //字符串容器，不是字符串
        sb.append("def");  //追加字符串
        sb.reverse();   //  反转字符串
        int length = sb.length();   // 获取字符串长度
        String  str = sb.toString();  //将字符串容器转换为字符串
        System.out.println(sb);


        StringJoiner sj = new StringJoiner(",","[","]");//字符串拼接器,可以指定分隔符，前缀，后缀
        StringJoiner add = sj.add("123").add("567");  //追加字符串
        int length1 = sj.length();         //获取字符串长度,是字符，逗号也算
        String string = sj.toString();     //将字符串拼接器转换为字符串
        System.out.println(length1);
        System.out.println(string);

    }
}
