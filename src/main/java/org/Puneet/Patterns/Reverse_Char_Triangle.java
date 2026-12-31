package org.Puneet.Patterns;

public class Reverse_Char_Triangle {
    public void solution(int n){
        for (int i = 0; i < n; i++) {
            for(char ch = (char) ('E' - i); ch<= 'E'; ch++){
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
}
