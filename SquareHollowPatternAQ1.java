package com.codegnan.patternsday14aq;

public class SquareHollowPatternAQ1 {

    public static void main(String[] args) {
        
        int n = 5; // size of the square
        
        // outer loop for rows
        for (int i = 1; i <= n; i++) {
            
            // inner loop for columns
            for (int j = 1; j <= n; j++) {
                
                // print stars for boundary cells
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // print space for hollow area
                }
            }
            System.out.println(); // move to next line
        }
    }
}
