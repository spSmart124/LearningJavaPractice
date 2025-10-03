package io.sri.learning;

public class MyArrayTest {
    public static void main(String[] args) {
        int[] arr = {10, 7, 8};

        Pair minMax = findMinMax(arr);
        System.out.println("Smallest Number is: " + minMax.min);
        System.out.println("Largest Number is: " + minMax.max);
    }

    static class Pair {
        int min;
        int max;

        public Pair() {

        }
    }

    static Pair findMinMax(int[] arr) {
        Pair minMax = new Pair();

        int i = 0;
        int arrLength = arr.length;

        if (arrLength % 2 == 0) {
            if (arr[0] < arr[1]) {
                minMax.min = arr[0];
                minMax.max = arr[1];
            } else {
                minMax.min = arr[1];
                minMax.max = arr[0];
            }

            i = 2;
        } else {
            minMax.min = arr[0];
            minMax.max = arr[0];

            i = 1;
        }

        while (i < arrLength - 1) {
            if (arr[i] < arr[i + 1]) {
                if (minMax.min > arr[i]) minMax.min = arr[i];
                if (minMax.max < arr[i + 1]) minMax.max = arr[i + 1];
            } else {
                if (minMax.min > arr[i + 1]) minMax.min = arr[i + 1];
                if (minMax.max < arr[i]) minMax.max = arr[i];
            }
            
            i += 2;
        }

        return minMax;
    }
}
