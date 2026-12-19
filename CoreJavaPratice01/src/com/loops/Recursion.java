
package com.loops;

import java.util.Scanner;

public class Recursion {

	static int findFact(int num) {

		// Base condition
		if (num == 0 || num == 1) {
			return 1;
		}

		// Recursive call
		return num * findFact(num - 1);
	}

	public static void main(String[] args) {

		System.out.println("Main method started");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		int num = sc.nextInt();

		int fact = findFact(num);

		System.out.println("Factorial = " + fact);

		sc.close();
	}
}
