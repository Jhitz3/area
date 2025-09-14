package com.vogella.eclipse.ide.first;
/*
 * 
( x ) You name your program LB01 HitzE1_01, where you change the LastName to your own last name and ## for the labnumber.
( x ) You program compiles without errors and warnings.
( x ) Your program tells the user what the program does.
( x ) Your program runs as indicated in the exercise, make sure you identify and address all the objectives in the exercise
( x ) Your code is easy to read and made appropriate use of spaces, indentation, and blank lines. ALSO PROPER GRAMMMAR NO TYPOS AND GOOD SENTENCE CASE
( x ) You followed the naming conventions and used a class name that starts with a capital letter, variable names that are full and descriptive and start with a lower case letter, and constant names that are in all capital letters.
( x ) Your code is well documented and has javadoc style comments before the class and main method.
           Comments need to be full and descriptive outlining the purpose of key elements in your code
( x ) Your code is efficiently written.
( x ) You are able to understand and explain any of the line items in your code.
 
 
 
Link Video: https://www.screencast.com/t/d6mg4n0r8Utn
 
*/

import java.util.Scanner;
import java.lang.Math;
public class Lab01HitzE1_01 {

	public static void main(String[] args) {			
		try (Scanner scnr = new Scanner(System.in)) {
			{
				double wallHeight;
				double wallWidth;
				double wallArea;
				
				// part (1): Output the information about the program and what the program does
						System.out.println("About this program:");
						System.out.println("This program is designed to help you figure out the area of the wall you are painting, and the amount of paint needed to do so.");
						System.out.println("The program will first prompt you to input the wall height and wall width. These measurements are in feet.");
						System.out.println("The program will then calculate the amount of gallons of paint needed, and also the amount of gallon cans needed to complete your project.");
						System.out.println();
				
				// part (2): Calculate and output the wall area
						System.out.println("Enter wall height (feet):");
						wallHeight = scnr.nextDouble();
						
						System.out.println("Enter wall width (feet):");
						wallWidth = scnr.nextDouble();
						
						wallArea = (wallHeight * wallWidth);
						System.out.println("Wall area: " + wallArea + " square feet");
					
				// Part (3): Calculate and output the amount of paint in gallons needed to paint the wall

				        System.out.print("Paint needed: ");
					    System.out.print(wallArea / 350);
					    System.out.println(" gallons");

				// Part (4): Calculate and output the number of 1 gallon cans needed to paint the wall, rounded up to nearest integer

				 	    System.out.print("Cans needed: ");
					    System.out.print(Math.ceil(wallArea / 350));
					    System.out.println(" can(s)");
			}
		}
	}
}
