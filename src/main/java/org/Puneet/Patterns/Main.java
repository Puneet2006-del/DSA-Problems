package org.Puneet.Patterns;

// Patterns = nested loops
// 1. Outer loop: count the number of lines (rows).
// 2. Inner loop: focus on the columns and connect them to the current row.
// 3. Print the characters (like *) inside the inner loop.
// 4. After the inner loop, move to a new line.
// 5. Observe symmetry (optional): useful for patterns like pyramids and diamonds.


public class Main {
    public static void main(String[] args) {

        First_Pattern_Square square = new First_Pattern_Square();
        square.solution(4);

        System.out.println();
        Right_Angled_Triangle right_triangle = new Right_Angled_Triangle();
        right_triangle.solution(4);

        System.out.println();
        Numaric_Triangle triangle = new Numaric_Triangle();
        triangle.solution(5);

        System.out.println();
        triangle.solution1(5);

        System.out.println();
        Reverse_Triangle r_triangle = new Reverse_Triangle();
        r_triangle.solution(5);

        System.out.println();
        Reverse_Numaric_Triangle r_n_triangle = new Reverse_Numaric_Triangle();
        r_n_triangle.solution(5);

        System.out.println();
        Pyramid pyramid = new Pyramid();
        pyramid.solution(5);

        System.out.println();
        Reverse_Pyramid r_pyramid = new Reverse_Pyramid();
        r_pyramid.solution(5);

        System.out.println();
        Diamond.solution(5);

        System.out.println();
        Binary_Triangle b_triangle = new Binary_Triangle();
        b_triangle.solution(5);

        System.out.println();
        Char_Triangle charTriangle = new Char_Triangle();
        charTriangle.solution(4);

        System.out.println();
        Inverted_Char_Triangle invertedCharTriangle = new Inverted_Char_Triangle();
        invertedCharTriangle.solution(5);

        System.out.println();
        Row_Character_Triangle rowCharacterTriangle = new Row_Character_Triangle();
        rowCharacterTriangle.solution(4);

        System.out.println();
        Char_Pyramid charPyramid = new Char_Pyramid();
        charPyramid.solution(5);

        System.out.println();
        Char_Pyramid2 charPyramid2 = new Char_Pyramid2();
        charPyramid2.solution(5);

        System.out.println();
        Reverse_Char_Triangle reverseCharTriangle = new Reverse_Char_Triangle();
        reverseCharTriangle.solution(5);

        System.out.println();
        Diamond_Stars diamondStars = new Diamond_Stars();
        diamondStars.solution(4);

        System.out.println();
        Core_ButterFly_Pattern coreButterFlyPattern = new Core_ButterFly_Pattern();
        coreButterFlyPattern.solution(5);

        System.out.println();
        Core_Matrix_Square coreMatrixSquare = new Core_Matrix_Square();
        coreMatrixSquare.solution(4);
    }
}