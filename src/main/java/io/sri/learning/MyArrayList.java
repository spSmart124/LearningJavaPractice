package io.sri.learning;

import java.util.ArrayList;

public class MyArrayList {
    public static void showThisClassMethodsExample() {
        // add method
        ArrayList<String> cars = new ArrayList<>();
        cars.add("Mercedez");
        cars.add("BMW");
        cars.add("Volkswagon");

        System.out.println("ArrayList.add() method example:");
        System.out.println("cars: " + cars);

        // add() method with index argument
        cars.add(1, "Maruti");
        System.out.println("ArrayList.add() method example with index argument: ");;
        System.out.println("cars: " + cars);

        // remove() method
        cars.remove(0);
        System.out.println("ArrayList.remove() method example with index argument: ");
        System.out.println("cars: " + cars);

        // foreach loop with ArrayList
        System.out.println("ArrayList foreach loop example: ");
        for (String car: cars) System.out.println(car);

        // set() method
        System.out.println("ArrayList.set() method example");
        cars.set(0, "Tata Nexon");
        System.out.println("cars: " + cars);

        // clear() method example
        System.out.println("ArrayList.clear() method example");
        cars.clear();
        System.out.println("cars: " + cars);
    }
}
