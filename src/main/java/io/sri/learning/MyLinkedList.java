package io.sri.learning;

import java.util.LinkedList;

public class MyLinkedList {
    public static void showThisClassMethodsExample() {
        // add method
        LinkedList<String> cars = new LinkedList<>();
        cars.add("BMW");
        cars.add("Mercedez");
        cars.add("Tata Nexon");
        cars.add("Maruti");

        System.out.println("LinkedList methods example");
        System.out.println("LinkedList.add() method example: ");
        System.out.println("cars: " + cars);

        cars.add(1, "Kia Sonet");
        System.out.println("LinkedList.add( method example with index argument: ");
        System.out.println("cars: " + cars);

        // size method
        System.out.println("LinkedList.size() method example: ");
        System.out.println("cars.size(): " + cars.size());

        // addFirst, addLast methods
        cars.addFirst("Audi");
        cars.addLast("McLaren");
        System.out.println("LinkedList.addFirst and LinkedList.addLast() methods example: ");
        System.out.println("cars: " + cars);

        // getFirst and getLast methods
        System.out.println("LinkedList.getFirst() and LinkedList.getLast() methods example: ");
        System.out.println("getFirst() car: " + cars.getFirst());
        System.out.println("getLast() car: " + cars.getLast());
    }
}
