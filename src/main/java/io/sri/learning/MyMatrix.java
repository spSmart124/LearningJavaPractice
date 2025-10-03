package io.sri.learning;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MyMatrix {
    public static void main(String[] args) {

        int[][] mat1 = {
                {2,5},
                {7,8}
        };
        int[][] mat2 = {
                {2,3},
                {1,2},
                {4,5}
        };

        ArrayList<ArrayList<Integer>> result = multiply(mat1, mat2);

        System.out.println("Multiplication of mat1 and mat2 is: ");
        for (ArrayList<Integer> row: result) {
            for (Integer val: row) {
                System.out.print(val);
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        int m = mat1.length;
        int n = mat1[0].length;
        int q = mat2.length;
        int p = mat2[0].length;

        if (n == q) {
            for (int i = 0; i < m; i++) {
                ArrayList<Integer> row = new ArrayList<>(Collections.nCopies(p, 0));
                result.add(row);
            }

            int val = 0;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < p; j++) {
                    for (int k = 0; k < n; k++) {
                        val += mat1[i][k] * mat2[k][j];
                    }

                    result.get(i).set(j, val);
                    val = 0;
                }
            }
        } else {
            System.out.println("The size of matrices mat1: [" + m + " x " + n + "] and mat2 [" + q + " x " + p + "] do not make them eligible for matrix multiplication as no of column: [" + n + "] of mat1 is not equal to no of row: [" + q + "].");
        }

        return result;
    }
}
