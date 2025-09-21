package Set;

import java.util.*;


public class HashMap01 {
    public static void main(String[] args) {
        /*
            利用HashMap统计计数
         */
        String[] arr = {"A", "B", "C", "D", "E"};
        ArrayList<String> list = new ArrayList<>();
        Random r = new Random();
        for (int i = 0; i < 80; i++) {
            int index = r.nextInt(arr.length);
            list.add(arr[index]);
        }
//        System.out.println(list);

        HashMap<String, Integer> map = new HashMap<>();
        for (String name : list) {
            if(map.containsKey(name)){
                Integer value = map.get(name);
                value++;
                map.put(name, value);
            }else{
                map.put(name, 1);
            }
        }
        System.out.println(map);

        int max = 0;
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            Integer value = entry.getValue();
            if(value > max){
                max = value;
            }
        }
        System.out.println(max);
        for (Map.Entry<String, Integer> entry : entries) {
            Integer value = entry.getValue();
            if(value == max){
                System.out.println(entry.getKey());
            }
        }
    }
}
