package io.sri.learning;

import java.util.ArrayList;
import java.util.Collections;

public class MySort {
    public static void showSortMethodExample() {
        ArrayList<String> cars = new ArrayList<>();
        cars.add("Mercedez");
        cars.add("BMW");
        cars.add("Volkswagon");

        System.out.println("cars before sorting: " + cars);
        Collections.sort(cars);
        System.out.println("cars after sorting: " + cars);

        Collections.sort(cars, Collections.reverseOrder());
        System.out.println("cars after reverse order: " + cars);
    }
}
