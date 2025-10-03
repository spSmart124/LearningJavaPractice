package io.sri.learning;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MyArrayTest1 {
    public static void main(String[] args) {

        // Binary search
        int[] myArr = {4, 5, 9, 11};
        int key = 5;
        int matchedIndex = searchBinary(myArr, key);
        if (matchedIndex == -1) {
            System.out.println("No match found for key: [" + key + "] in the array: " + Arrays.toString(myArr));
        } else {
            System.out.println("Match found for key: [" + key + "] at index: [" + matchedIndex + "] in the array: " + Arrays.toString(myArr));
        }

        int[] arr = {12, 3, 9, 15, 1};
        Pair minmax = findMinMax(arr);

        System.out.println("Smallest number is: " + minmax.min);
        System.out.println("Highest number is: " + minmax.max);

    }

    public static int searchBinary(int[] arr, int key) {
        int matchedIndex = 0;
        int arrLength = arr.length;
        int startIndex = 0;
        int endIndex = arrLength - 1;
        int midIndex = 0;

        do {
            if (arrLength <= 2) {
                if (arr[startIndex] == key) {
                    matchedIndex = startIndex;
                    break;
                } else if ((arr[endIndex]) == key) {
                    matchedIndex = endIndex;
                    break;
                } else {
                    matchedIndex = -1;
                    break;
                }
            }

            midIndex = arrLength / 2;
            if (arr[midIndex] == key) {
                matchedIndex = midIndex;
                break;
            } else if (key < arr[midIndex]) {
                endIndex = midIndex - 1;
            } else {
                startIndex = midIndex + 1;
            }

            arrLength = endIndex - startIndex + 1;

        } while (arrLength > 0);

        return matchedIndex;
    }

    static class Pair {
        int min;
        int max;

        public Pair() {

        }
    }

    static Pair findMinMax(int[] arr) {
        Pair minmax = new Pair();
        int i = 0;
        int arrLength = arr.length;

        if (arrLength % 2 == 0) {
            if (arr[0] < arr[1]) {
                minmax.min = arr[0];
                minmax.max = arr[1];
            } else {
                minmax.min = arr[1];
                minmax.max = arr[0];
            }

            i = 2;
        } else {
            minmax.min = arr[0];
            minmax.max = arr[0];

            i = 1;
        }

        while (i < arrLength - 1) {
            if (arr[i] < arr[i + 1]) {
                if (minmax.min > arr[i]) minmax.min = arr[i];
                if (minmax.max < arr[i + 1]) minmax.max = arr[i + 1];
            } else {
                if (minmax.min > arr[i + 1]) minmax.min = arr[i + 1];
                if (minmax.max < arr[i]) minmax.max = arr[i];
            }

            i += 2;
        }

        return minmax;
    }
}
