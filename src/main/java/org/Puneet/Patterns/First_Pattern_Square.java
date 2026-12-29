package org.Puneet.Patterns;

// Patterns = nested loops
// 1. Outer loop: count the number of lines (rows).
// 2. Inner loop: focus on the columns and connect them to the current row.
// 3. Print the characters (like *) inside the inner loop.
// 4. After the inner loop, move to a new line.
// 5. Observe symmetry (optional): useful for patterns like pyramids and diamonds.

public class First_Pattern_Square {

    public void solution(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        First_Pattern_Square square = new First_Pattern_Square();
        square.solution(4);
    }
}
