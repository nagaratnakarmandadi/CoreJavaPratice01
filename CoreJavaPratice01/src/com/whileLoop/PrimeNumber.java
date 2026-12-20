package com.whileLoop;

import java.util.Scanner;

public class PrimeNumber {
	static boolean isPrime(int num) {
		boolean flag = true;
		if (num == 0 || num == 1) {
			return false;

		}
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				flag = false;
				break;
			}
		}
		return flag;

	}

	static void primeNum(int num) {
		for (int i = 0; i <= num; i++) {
			if (isPrime(i)) {
				System.out.print(i + " ");
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int num = sc.nextInt();
		primeNum(num);

		sc.close();

	}

}
