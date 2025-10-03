package io.sri.learning;

import java.util.HashMap;

public class MyHashMap {
    public static void showThisClassMethodsExample() {

        // put method
        HashMap<String, String> capitalCities = new HashMap<>();
        System.out.println("capitalCities before put method: " + capitalCities);
        capitalCities.put("England", "London");
        capitalCities.put("India", "Delhi");
        capitalCities.put("USA", "Washington");
        capitalCities.put("France", "Paris");

        System.out.println("capitalCities after put method: " + capitalCities);
    }
}
