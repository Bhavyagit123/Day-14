package com.codegnan.patternexamples;

public class FloydsTriangleLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5; // number of rows
        char ch = 'A'; // starting letter

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }

	}

}
