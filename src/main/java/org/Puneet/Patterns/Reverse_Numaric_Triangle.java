package org.Puneet.Patterns;

public class Reverse_Numaric_Triangle {

    public void solution(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-i+1 ; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

}
