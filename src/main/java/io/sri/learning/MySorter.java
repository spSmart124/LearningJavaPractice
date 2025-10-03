package io.sri.learning;

import java.util.Arrays;

public class MySorter {
    public static void main(String[] args) {
        //Quick sort
//        int[] quickSortArr = {5,1,3,2,9,6};
        int[] quickSortArr = {1, 2, 3, 5, 6, 9};
        System.out.println("Original array for quick sort is: " + Arrays.toString(quickSortArr));
        quickSort(quickSortArr, 0, quickSortArr.length - 1);
        System.out.println("Quick sorted array is: " + Arrays.toString(quickSortArr));

        //Merge sort
        int[] mergeSortArr = {5,1,7,3,4};
        System.out.println("Original array for merge sort is: " + Arrays.toString(mergeSortArr));
        mergeSort(mergeSortArr, 0, mergeSortArr.length - 1);
        System.out.println("Merge sorted array is: " + Arrays.toString(mergeSortArr));

        // Bubble sort Ascending
        int[] arr = {5,1,3,2};
        int[] sortedArr = bubbleSort(arr, SortOrder.ASCENDING);

        System.out.println("Original array is: " + Arrays.toString(arr));
        System.out.println("Sorted array in the sort order: " + SortOrder.ASCENDING + " is: " + Arrays.toString(sortedArr));

        // Bubble sort Descending
        int[] sortedArrDesc = bubbleSort(arr, SortOrder.DESCENDING);

        System.out.println("Sorted array in the sort order: " + SortOrder.DESCENDING + " is: " + Arrays.toString(sortedArrDesc));

        // Selection sort
        int[] sortedArrAscSelection = selectionSort(arr, SortOrder.ASCENDING);
        System.out.println("Sorted array in the sort order: " + SortOrder.ASCENDING + " using selection sort is: " + Arrays.toString(sortedArrAscSelection));


        int[] sortedArrDescSelection = selectionSort(arr, SortOrder.DESCENDING);
        System.out.println("Sorted array in the sort order: " + SortOrder.DESCENDING + " using selection sort is: " + Arrays.toString(sortedArrDescSelection));
    }

    //Quick Sort
    public static void quickSort(int[] arr, int l, int r) {
        if (l < r) {
            int pi = partition(arr, l, r);

            // Left quick sort
            quickSort(arr, l, pi - 1);

            // Right quick sort
            quickSort(arr, pi + 1, r);
        }
    }

    // Hoare's partition algorithm
    public static int partition(int[] arr, int l, int r) {
        int pivot = arr[l];
        int i = l - 1;
        int j = r + 1;

        while (true) {
            do {
                i++;
            } while (arr[i] < pivot);

            do {
                j--;
            } while (arr[j] > pivot);

            if (i < j) MyHeapAlgo.swap(arr, i, j); else break;
        }

        return j;
    }

    // Merge Sort
    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r -l) / 2;

            // Left subarray
            mergeSort(arr, l, m);

            // Right subarray
            mergeSort(arr, m + 1, r);

            // merge
            merge(arr, l, m, r);

        }
    }

    public static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r -m;

        int[] leftSubArray = new int[n1];
        int[] rightSubArray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftSubArray[i] = arr[l + i];
        }

        for (int i = 0; i < n2; i++) {
            rightSubArray[i] = arr[m + 1 + i];
        }

        int i = 0, j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            if (leftSubArray[i] <= rightSubArray[j]) {
                arr[k] = leftSubArray[i];
                i++;
                k++;
            } else {
                arr[k] = rightSubArray[j];
                j++;
                k++;
            }
        }

        // Copy remaining element from left subarray
        while (i < n1) {
            arr[k] = leftSubArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightSubArray[j];
            j++;
            k++;
        }
    }

    // Bubble sort
    public static int[] bubbleSort(int[] arr, SortOrder sortOrder) {
        int[] sortedArr = arr.clone();
        int length = arr.length;

        if (sortOrder == SortOrder.ASCENDING) {
            for (int i = length - 1; i > 0; i--) {
                for (int j = 0; j < i; j++) {
                    if (sortedArr[j] > sortedArr[j + 1]) {
                        swap(sortedArr, j, j + 1);
                    }
                }
            }
        } else if (sortOrder == SortOrder.DESCENDING) {
            for (int i = length - 1; i > 0; i--) {
                for (int j = 0; j < i; j++) {
                    if (sortedArr[j] < sortedArr[j + 1]) {
                        swap(sortedArr, j, j + 1);
                    }
                }
            }
        } else {
            throw new RuntimeException("The provided sort order: " + sortOrder + " is unknown.");
        }

        return sortedArr;
    }

    enum SortOrder {
        ASCENDING,
        DESCENDING;
    }

    public static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public static int[] selectionSort(int[] arr, SortOrder sortOrder) {
        int[] sortedArr = arr.clone();
        int length = arr.length;

        if (sortOrder == SortOrder.ASCENDING) {
            for (int i = 1; i < length; i++) {
                for (int j = i; j > 0; j--) {
                    if (sortedArr[j] < sortedArr[j - 1]) swap(sortedArr, j, j - 1);
                    else break;
                }
            }
        } else if (sortOrder == SortOrder.DESCENDING) {
            for (int i = 1; i < length; i++) {
                for (int j = i; j > 0; j--) {
                    if (sortedArr[j] > sortedArr[j - 1]) swap(sortedArr, j, j - 1);
                    else break;
                }
            }

        } else {
            throw new RuntimeException("The provided sort order: " + sortOrder + " is unknown.");
        }

        return sortedArr;
    }
}
