package HASHMAP;

import java.util.HashMap;
import java.util.Map;

public class Main {

    static void HashMapMethods(){
       // syntax
       Map<String, Integer> mp = new HashMap<>();
       // adding elements
       mp.put("Akash", 21);
       mp.put("Yash", 26);
       mp.put("Lav", 17);
       mp.put("Rishika", 19);
       mp.put("Harry", 18);
       // getting value of a key from hashmaps
       System.out.println(mp.get("Yash"));
       System.out.println(mp.get("Rahul"));
       // changing/updating value of a key in the hashmap
       mp.put("Akash", 25); // Akash - 25
       System.out.println(mp.get("Akash")); // 25
       // removing a pair from the hashmap
       System.out.println(mp.remove("Akash")); // 25
       System.out.println(mp.remove("Riya")); // null
       // checking if a key is in the HashMaps
       System.out.println(mp.containsKey("Akash")); // false
       System.out.println(mp.containsKey("Yash")); // true
       mp.putIfAbsent("Yashika", 30); // will enter
       mp.putIfAbsent("Yash", 30); // will not enter
       // get all keys in the Hashmap
       System.out.println(mp.keySet());
       // get all the values in the Hashmap
       System.out.println(mp.values());
       // get all entries in the Hashmap
       System.out.println(mp.entrySet());
       // Traversing all entries of Hashmap - multiple methods
       for(String key : mp.keySet()){
        System.out.printf("Age of %s is %d\n", key, mp.get(key));
       }
       System.out.println();
       for(Map.Entry<String, Integer> e : mp.entrySet()){
        System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
       }
       System.out.println();
       for(var e : mp.entrySet()){
        System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
       }
       
    }
    public static void main(String[] args) {
        HashMapMethods();
    }
}
