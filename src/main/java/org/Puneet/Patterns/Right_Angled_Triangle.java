package org.Puneet.Patterns;

public class Right_Angled_Triangle {
    public void solution_right_angled(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
