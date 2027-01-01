package org.Puneet.Patterns;

public class Core_ButterFly_Pattern {
    public void solution(int n){
        int space = 2 * n - 2;
        for (int i = 1; i <= 2*n-1; i++) {
            int stars= i;
            if (i>n) {
                stars = 2 * n - i;
            }
            for (int j = 1; j <= stars ; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <=space ; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <=stars ; j++) {
                System.out.print("*");
            }
            if (i < n){
                space -=2;
            }
            else
                space +=2;
            System.out.println();

        }
    }

}
