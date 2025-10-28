package com.codegnan.patternsday14aq;

public class FloydsTriangleLettersAQ5 {

	public static void main(String[] args) {
		int n = 5; // number of rows
        char ch = 'A'; // starting letter

        // outer loop for rows
        for (int i = 1; i <= n; i++) {
            
            // inner loop for printing letters
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++; // move to next alphabet
            }
            
            System.out.println(); // next line after each row
        }

	}

}
