package com.syeed.eservices.registration;

import java.util.*;

public class FailFastDemo {
    public static void main(String[] args) {
        List<String> apps = new ArrayList<>(List.of("APPROVED", "REJECTED", "APPROVED", "REJECTED"));

apps.removeIf(status -> status.equals("APPROVED"));
        System.out.println(apps);
    }
}