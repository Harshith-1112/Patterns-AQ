package com.codegnan.patternsday14aq;

public class NumberTrianglePatternAQ6 {

	public static void main(String[] args) {
		int n = 6; // number of rows

        // outer loop for rows
        for (int i = 1; i <= n; i++) {

            // print leading spaces
            for (int a = i; a < n; a++) {
                System.out.print(" ");
            }

            // print numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            System.out.println(); // move to next line
        }

	}

}
