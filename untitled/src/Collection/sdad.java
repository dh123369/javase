package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class sdad {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("000");
        ListIterator<String> it1 = list.listIterator();
        while(it1.hasNext()){
            String str = it1.next();
            if (str.equals("000")){
                it1.add("ccc");
            }
        }
        System.out.println(list);

    }
}
