package org.Puneet.Patterns;

public class Core_Square_Pattern {
    public void solution(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j==0 || i == n-1 || j == n-1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Core_Square_Pattern coreSquarePattern = new Core_Square_Pattern();
        coreSquarePattern.solution(4);
    }
}
