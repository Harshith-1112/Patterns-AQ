package com.codegnan.patternsday14aq;

public class DiamondHollowPatternAQ2 {

	public static void main(String[] args) {
		 int n = 6; // height of the upper half

	        // * Upper half of diamond
	        for (int i = 1; i <= n; i++) {

	            // print leading spaces
	            for (int a = i; a < n; a++) {
	                System.out.print(" ");
	            }

	            // print stars and hollow spaces
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                if (j == 1 || j == (2 * i - 1)) {
	                    System.out.print("*");
	                } else {
	                    System.out.print(" ");
	                }
	            }

	            System.out.println();
	        }

	        // * Lower half of diamond
	        for (int i = n - 1; i >= 1; i--) {

	            // print leading spaces
	            for (int a = n; a > i; a--) {
	                System.out.print(" ");
	            }

	            // print stars and hollow spaces
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                if (j == 1 || j == (2 * i - 1)) {
	                    System.out.print("*");
	                } else {
	                    System.out.print(" ");
	                }
	            }

	            System.out.println();
	        }

	}

}
