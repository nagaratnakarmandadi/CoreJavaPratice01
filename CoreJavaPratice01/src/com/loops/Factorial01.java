package com.loops;

import java.util.Scanner;

public class Factorial01 {
	int findFactorial(int num) {
		int fact = 1;
		for (int i = 1; i <= num; i++) {
			fact = fact * i;

		}
		System.out.println(fact);

		return num;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		Factorial01 f = new Factorial01();
		f.findFactorial(n);

		sc.close();

	}

}
