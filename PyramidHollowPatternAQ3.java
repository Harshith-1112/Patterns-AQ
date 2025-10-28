package com.codegnan.patternsday14aq;

public class PyramidHollowPatternAQ3 {

	public static void main(String[] args) {
		int n = 5; // height of the pyramid

        // outer loop for rows
        for (int i = 1; i <= n; i++) {

            // print leading spaces
            for (int a = i; a < n; a++) {
                System.out.print("  ");
            }

            // print stars and hollow spaces
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1) || i == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

	}

}
