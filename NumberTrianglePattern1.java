package com.codegnan.patternexamples;

public class NumberTrianglePattern1 {
	public static void main(String[] args) {
		int n = 6; // number of rows

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            // Print numbers with a space
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            System.out.println();
        }
	}
	

}
