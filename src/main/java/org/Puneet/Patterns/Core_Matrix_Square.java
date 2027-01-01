package org.Puneet.Patterns;

import static java.lang.Math.min;

public class Core_Matrix_Square {
    public void solution(int n) {
        int size = 2 * n - 1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int top = i;
                int left = j;
                int right = size - 1 - j;
                int bottom = size - 1 - i;

                int distance = min(min(top, bottom), min(left, right));
                System.out.print(n - distance + " ");
            }
            System.out.println();
        }
    }

}



