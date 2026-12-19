package com.loops;

import java.util.Scanner;

public class Factors {

	public static void main(String[] args) {
		System.out.println("main mehtod started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println(n);
		System.out.println("main method ended");
		sc.close();

	}

}
