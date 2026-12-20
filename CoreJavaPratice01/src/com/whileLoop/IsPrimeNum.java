package com.whileLoop;

import java.util.Scanner;

public class IsPrimeNum {
	static boolean isPrime(int num) {
		boolean flag = true;
		if (num == 0 || num == 1) {
			return false;
		}
		for (int i = 2; i <= num / 2; i++) {
			if (num % i == 0) {
				flag = false;
				break;
			}
		}
		return flag;
	}

	static void primeNum(int num) {
		for (int i = 0; i <= num; i++) {
			if (isPrime(i))
				System.out.println(i + " ");
		}

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number ");
		int num = sc.nextInt();
		boolean flag = isPrime(num);
		if (flag) {
			System.out.println("prime number ");
		} else {
			System.out.println("is not the prime number ");
		}

		sc.close();

	}

}
