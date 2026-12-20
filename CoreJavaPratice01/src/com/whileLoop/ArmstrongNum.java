package com.whileLoop;

import java.util.Scanner;

public class ArmstrongNum {
	static boolean ArmsNum(int num) {
		boolean status = false;
		int r = 0;
		int sumP = 0;
		int temp = num;
		while (num != 0) {
			r = num % 10;
			num = num / 10;
			sumP = sumP + r * r * r;

		}
		if (temp == sumP) {
			status = true;
		}

		return status;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int num = sc.nextInt();
		boolean arms = ArmsNum(num);
		if (arms) {
			System.out.println("armstrong number");
		} else {
			System.out.println("not armstrong number ");
		}

		sc.close();

	}

}
