package com.loops;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int num = sc.nextInt();
		int sum = 1;
		for (int i = 1; i <= num; i++) {
			sum = sum * i;

		}
		System.out.println(sum);

		sc.close();

	}

}
