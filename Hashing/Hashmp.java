package Hashing;

import java.util.*;

public class Hashmp {
    public static void main(String[] args) {
        HashMap<String, Integer> hm=new HashMap<>();
        hm.put("India",100);
        hm.put("china",90);
        hm.put("Usa",60);

        Set<String> keys=hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("Key: "+ k +", value: "+ hm.get(k));
        }
    }
}
