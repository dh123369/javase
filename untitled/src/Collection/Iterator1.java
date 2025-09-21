package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;


public class Iterator1 {
    public static void main(String[] args) {
        //迭代器遍历
        //1.创建一个集合并添加元素
        Collection<String> collection = new ArrayList<>();
        collection.add("aaaa");
        collection.add("bbbb");
        collection.add("cccc");
        collection.add("dddd");

        //2.获取迭代器的对象
        // 迭代器就好比是一个箭头，默认指向集合的0索引的位置
        java.util.Iterator<String> it = collection.iterator();
        //3.利用循环不断的去获取集合中的每一个元素
        while (it.hasNext()){
            //4.next方法的两件事情，获取元素并移动指针
            String str = it.next();

            System.out.println(str);
        }

        //增强for循环遍历
        for (String s : collection) {
            System.out.println(s);
        }

        //匿名内部类遍历
//        collection.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.println(s);
//            }
//        });

        //lambda表达式遍历,简单形式
        collection.forEach( s->System.out.println(s));

       List<String> list = new ArrayList<>();
       ListIterator<String> it1 = list.listIterator();
       list.add("aaa");
       list.add("bbb");
       list.add("000");
       while(it1.hasNext()){
           String str = it1.next();
           if (str.equals("000")){
               it1.add("ccc");
           }
       }

    }
}
