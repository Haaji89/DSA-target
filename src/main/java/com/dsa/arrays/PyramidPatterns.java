package com.dsa.arrays;

public class PyramidPatterns {

    public static void LeftPyramid(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    //Half Pyramid of Numbers
    public static void HalfPyramidNumbers(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        LeftPyramid(3);
        HalfPyramidNumbers(7);
    }
}
