package ArrayList;

import java.util.ArrayList;

public class demo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        //添加元素
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");

        //删除元素
        boolean b = list.remove("b");//删除指定元素,返回值是boolean类型
        String remove = list.remove(1);//删除指定索引的元素,返回值是被删除的元素，
        System.out.println(remove);

        //修改元素
        String d = list.set(1, "e");  //返回值是被修改之前的值
        System.out.println(d);

        //查询元素
        String s = list.get(1); //返回指定索引的元素
        System.out.println(s);

        //遍历
        for (int i = 0; i < list.size(); i++) {            //list.size()获取集合的长度
            String s1 = list.get(i);
            System.out.println(s1);

        }

        System.out.println(list);
    }
}
