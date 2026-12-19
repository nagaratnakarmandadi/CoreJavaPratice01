package com.loops;

import java.util.Scanner;

public class BreakContinue {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		for (int i = 1; i <= num; i++) {
			if (i == 5) {
				break;
			}
			System.out.println(i);
		}
		System.out.println("********continue*******");
		for (int i = 1; i <= num; i++) {
			if (i == 5) {
				continue;
			}
			System.out.println(i);
		}
		System.out.println("main method ended");
		sc.close();
	}

}
