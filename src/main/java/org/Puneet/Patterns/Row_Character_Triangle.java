package org.Puneet.Patterns;

public class Row_Character_Triangle {

    public void solution(int n){
        for (int i = 1 ; i <= n ; i++) {
            for (char ch = 'A'; ch <= 'A' + i ; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }

    }
}
