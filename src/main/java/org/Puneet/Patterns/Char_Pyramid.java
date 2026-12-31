package org.Puneet.Patterns;

public class Char_Pyramid {

    public void solution(int n){
        for (int i = 1; i <= n; i++) {
            for (char j = 'A'; j <= 'A' + n - i ; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Char_Pyramid charPyramid = new Char_Pyramid();
        charPyramid.solution(5);
    }

}
