package com.loops;

import java.util.Scanner;

public class Factors01 {
	void findFactors(int num) {
		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				System.out.println(i);
			}
		}
		System.out.println(num);
	}

	public static void main(String[] args) {
		System.out.println("main method statred ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		Factors01 f = new Factors01();
		f.findFactors(num);
		System.out.println("main method ended");
		sc.close();

	}

}
