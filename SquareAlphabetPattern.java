package com.codegnan.patternexamples;

public class SquareAlphabetPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4; // number of rows (and columns)
        char ch = 'A'; // starting character

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }

	}

}
