package COLLECTIONS;

import java.util.HashMap;
import java.util.Map;

public class MapInterfaceExamples {
    public static void main(String[] args) {
        Map<Integer, String> mp=new HashMap<>();
        mp.put(3, "Aman");
        mp.put(1, "Rohan");
        mp.put(2, "Riya");
        System.out.println(mp);
        System.out.println(mp.get(2)); // false
        System.out.println(mp.containsKey(4));
        System.out.println(mp.containsValue("Riya")); // true
    }
}
