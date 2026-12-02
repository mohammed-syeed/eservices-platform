package com.syeed.eservices.registration;

import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("C", "A", "B", "A"));
        Set<String> hashSet = new HashSet<>(list);
        Set<String> treeSet = new TreeSet<>(list);
        Set<String> linkedSet = new LinkedHashSet<>(list);

        System.out.println("List          : " + list);// CABA
        System.out.println("HashSet       : " + hashSet);//CAB
        System.out.println("TreeSet       : " + treeSet);//ABC
        System.out.println("LinkedHashSet : " + linkedSet);//CAB
    }
}