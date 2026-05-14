package collectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class listsLearn {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.set(0, 43);
        list.add(1, 112);
        list.remove(Integer.valueOf(2) );
        System.out.println(list);




        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        System.out.println(fruits);


        // for (String fruit : fruits) {
        //     System.out.println(fruit);
        // }

        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
    }
    }
}