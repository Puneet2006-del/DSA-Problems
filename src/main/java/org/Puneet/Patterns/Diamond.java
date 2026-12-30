package org.Puneet.Patterns;

public class Diamond {
    public static void solution(int n){
        Pyramid pyramid = new Pyramid();
        Reverse_Pyramid r_pyramid = new Reverse_Pyramid();
        pyramid.solution(n);
        r_pyramid.solution(n);
    }

    public static void main(String[] args) {
        Diamond.solution(5);
    }
}
