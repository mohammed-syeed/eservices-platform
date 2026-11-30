package com.syeed.eservices.registration;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DuplicateTest {

    // ❌ WITHOUT hashCode
    static class BadKey {
        String crNumber;
        BadKey(String crNumber) { this.crNumber = crNumber; }

        @Override
        public boolean equals(Object o) {
            return o instanceof BadKey k && k.crNumber.equals(crNumber);
        }
    }

    // ✅ WITH hashCode
    static class GoodKey {
        String crNumber;
        GoodKey(String crNumber) { this.crNumber = crNumber; }

        @Override
        public boolean equals(Object o) {
            return o instanceof GoodKey k && k.crNumber.equals(crNumber);
        }

        @Override
        public int hashCode() { return Objects.hash(crNumber); }
    }

    public static void main(String[] args) {
        Map<BadKey, String> bad = new HashMap<>();
        bad.put(new BadKey("1234567"), "APP-001");
        System.out.println("BAD  → duplicate found? " + bad.containsKey(new BadKey("1234567")));

        Map<GoodKey, String> good = new HashMap<>();
        good.put(new GoodKey("1234567"), "APP-001");
        System.out.println("GOOD → duplicate found? " + good.containsKey(new GoodKey("1234567")));
    }
}