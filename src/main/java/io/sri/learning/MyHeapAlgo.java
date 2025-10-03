package io.sri.learning;

import java.util.Arrays;

public class MyHeapAlgo {
    public static void main (String[] args) {
        // Build Heap
        int[] myHeap = {17,13,2,5,6,1,3,4,2,3,4};
        
        // Heap structure
        //                17
        //               /   \
        //              13    2
        //             /  \   / \
        //            5    6  1  3
        //           / \  /  \
        //          4   2 3   4

        System.out.println("Original heap is: " + Arrays.toString(myHeap));

        // Min heap
        int[] minHeap = buildHeap(myHeap, myHeap.length, HeapOrder.MIN);
        System.out.println("Min heap is: ");
        printHeap(minHeap, minHeap.length);

        // Max heap
        int[] maxHeap = buildHeap(myHeap, myHeap.length, HeapOrder.MAX);
        System.out.println("Max heap is: ");
        printHeap(maxHeap, maxHeap.length);

        // MinHeap
        int[] heap = new int[6];
        int[] unsortedArray = {4,5,1,3,9,2};
        int length = unsortedArray.length;

        for (int size = 0; size < length; size++) {
            insertMinHeap(heap, size, unsortedArray[size]);
        }

        System.out.println("MinHeap array of unsorted array: " + Arrays.toString(unsortedArray) + " is: " + Arrays.toString(heap));}

    //Build Heap
    public static int[] buildHeap(int[] heap, int heapSize, HeapOrder heapOrder) {
        int[] builtUpHeap = heap.clone();
        int nonLeafIndex = heapSize / 2 - 1;

        for (int startIndex = nonLeafIndex; startIndex >= 0; startIndex--) {
            heapify(builtUpHeap, heapSize, startIndex, heapOrder);
        }

        return builtUpHeap;
    }

    // Print heap
    public static void printHeap(int[] heap, int heapSize) {
        for (int i = 0; i < heapSize; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    // Heapify
    public static void heapify(int[] heap, int heapSize, int nonLeafIndex, HeapOrder heapOrder) {
        int leftChildIndex = 2 * nonLeafIndex + 1;
        int rightChildIndex = 2 * nonLeafIndex + 2;

        if (heapOrder == HeapOrder.MIN) {
            int smallestValueIndex = nonLeafIndex;

            if (rightChildIndex < heapSize && heap[smallestValueIndex] > heap[rightChildIndex]) {
                smallestValueIndex = rightChildIndex;
            }

            if (leftChildIndex < heapSize && heap[smallestValueIndex] > heap[leftChildIndex]) {
                smallestValueIndex = leftChildIndex;
            }

            if (smallestValueIndex != nonLeafIndex) {
                swap(heap, nonLeafIndex, smallestValueIndex);
                nonLeafIndex = smallestValueIndex;

                heapify(heap, heapSize, nonLeafIndex, heapOrder);
            }

        } else if (heapOrder == HeapOrder.MAX) {
            int larestValueIndex = nonLeafIndex;

            if (rightChildIndex < heapSize && heap[larestValueIndex] < heap[rightChildIndex]) {
                larestValueIndex = rightChildIndex;
            }

            if (leftChildIndex < heapSize && heap[larestValueIndex] < heap[leftChildIndex]) {
                larestValueIndex = leftChildIndex;
            }

            if (larestValueIndex != nonLeafIndex) {
                swap(heap, nonLeafIndex, larestValueIndex);
                nonLeafIndex = larestValueIndex;

                heapify(heap, heapSize, nonLeafIndex, heapOrder);
            }
        } else {
            throw new RuntimeException("The heap order: " + heapOrder + " is unknown.");
        }
    }

    public enum HeapOrder {
        MIN,
        MAX;
    }

    public static void insertMinHeap(int[] heap, int size, int value) {
        heap[size] = value;
        int index = size;
        int parentIndex = (index - 1) / 2;

        while (index > 0 && heap[parentIndex] > heap[index]) {
            swap(heap, index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    public static void swap(int[] heap, int i, int j) {
        int t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }
}
