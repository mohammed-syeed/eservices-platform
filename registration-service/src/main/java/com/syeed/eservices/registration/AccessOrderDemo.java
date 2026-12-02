package com.syeed.eservices.registration;

import java.util.*;

public class AccessOrderDemo {
    public static void main(String[] args) {
        Map<String, String> map = new LinkedHashMap<>(16, 0.75f, true);
        map.put("A", "Apple");
        map.put("B", "Banana");
        map.put("C", "Cherry");
        System.out.println("After puts : " + map.keySet());

        map.get("A");   // use A
        System.out.println("After get A: " + map.keySet());
    }
}