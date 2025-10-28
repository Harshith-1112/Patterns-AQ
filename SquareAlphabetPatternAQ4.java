package com.codegnan.patternsday14aq;

public class SquareAlphabetPatternAQ4 {

	public static void main(String[] args) {
		 int n = 4; // number of rows (and columns)
	        char ch = 'A'; // starting character
	        
	        // outer loop for rows
	        for (int i = 1; i <= n; i++) {
	            
	            // inner loop for columns
	            for (int j = 1; j <= n; j++) {
	                System.out.print(ch);
	                ch++; // move to next alphabet
	            }
	            
	            System.out.println(); // next line after each row
	        }

	}

}
