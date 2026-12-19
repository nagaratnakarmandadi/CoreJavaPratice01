package com.loops;

import java.util.Scanner;

public class PerfectNum {
	static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		if (n == sum) {
			status = true;
		}
		return status;

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		boolean isperfect = isPerfect(n);
		if (isperfect) {
			System.out.println("perfect number ");

		} else {
			System.out.println("not a perfect number ");
		}
		sc.close();

	}

}
