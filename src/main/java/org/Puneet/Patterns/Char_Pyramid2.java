package org.Puneet.Patterns;

public class Char_Pyramid2 {
    public void solution(int n){
        for (int i = 0; i < n ; i++) {
            char character = (char) ('A' + i);
            for (char j = 0; j <= i ; j++) {
                System.out.print(character);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Char_Pyramid2 charPyramid2 = new Char_Pyramid2();
        charPyramid2.solution(5);
    }
}
