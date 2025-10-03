package io.sri.learning;

import java.util.*;

public class MyHash {
    public static void main(String[] args) {
        // Find itinerary from list of tickets
        List<List<String>> tickets = Arrays.asList(
                Arrays.asList("Delhi", "Bengaluru"),
                Arrays.asList("Bombay", "Goa"),
                Arrays.asList("Goa", "Chennai"),
                Arrays.asList("Chennai", "Delhi")
        );

        System.out.println("The tickets: " + tickets + " forms itinerary: " + findItinerary(tickets));

        //Check if set A is a subset of B
        int[] a = {3,5,2,7,1,9};
        int[] b = {3,1,2,10};

        System.out.println("Set b: " + Arrays.toString(b) + " is a subset of set a: " + Arrays.toString(a) + " is: " + isSubset(a, b));
    }

    // Find itinerary from list of tickets
    public static List<List<String>> findItinerary(List<List<String>> tickets) {
        List<List<String>> itinerary = new ArrayList<>();
        Map<String, String> forwardJourneyTickets = new HashMap<>();
        Map<String, String> reverseJourneyTickets = new HashMap<>();

        for (List<String> ticket: tickets) {
            forwardJourneyTickets.put(ticket.get(0), ticket.get(1));
            reverseJourneyTickets.put(ticket.get(1), ticket.get(0));
        }

        // Find starting place
        String startingPlace = "";
        for (String place: forwardJourneyTickets.keySet()) {
            if (!reverseJourneyTickets.containsKey(place)) startingPlace = place;
        }

        String currentPlace = startingPlace;
        while(forwardJourneyTickets.containsKey(currentPlace)) {
            List<String> tempJourney = new ArrayList<>();
            tempJourney.add(currentPlace);
            tempJourney.add(forwardJourneyTickets.get(currentPlace));
            itinerary.add(tempJourney);
            currentPlace = forwardJourneyTickets.get(currentPlace);
        }

        return itinerary;
    }

    // Check if set A is a subset of set B
    public static boolean isSubset(int[] a, int[] b) {
        Set<Integer> hashSet = new HashSet<>();

        for (int value: a) hashSet.add(value);
        for (int value: b) {
            if (!hashSet.contains(value)) return false;
        }

        return true;
    }
}
