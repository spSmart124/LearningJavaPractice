package io.sri.learning;

import java.util.ArrayList;
import java.util.Iterator;

public class MyIterator {
    public static void showThisClassMethodsExample() {

        ArrayList<String> cars = new ArrayList<>();
        cars.add("Mercedez");
        cars.add("BMW");
        cars.add("Volkswagon");

        // hasNext() method
        System.out.println("hasNext() method example");
        Iterator<String> it = cars.iterator();
        if (it.hasNext()) System.out.println("elements are present in this iterator: " + it);

        // next() method
//        System.out.println("next() method example");
//        while (it.hasNext()) {
//            System.out.println("car: " + it.next());
//        }

        // remove() method
        // remove all but "BMW"
        System.out.println("remove() method example");
//        System.out.println("length of iterator before remove: ");
        while (it.hasNext()) {
            String car = it.next();
            System.out.println("removing car: " + car);
            if (car.equals("BMW")) {
                it.remove();
            }
        }

        System.out.println("cars: " + cars);
        System.out.println("looping iterator");
        while (it.hasNext()) {
            System.out.println("car: " + it.next());
        }
    }
}
