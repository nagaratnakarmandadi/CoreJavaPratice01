package com.whileLoop;

import java.util.Scanner;

public class ArmstrongNumber {
	static boolean isArmsNum(int num) {
		boolean flag = false;
		int r = 0;
		int sumP = 0;
		int temp = num;
		String str = Integer.toString(temp);
		int digitCount = str.length();
		while (num != 0) {
			r = num % 10;
			num = num / 10;
			sumP = (int) (sumP + Math.pow(r, digitCount));
		}
		if (temp == sumP) {
			flag = true;
		}
		return flag;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int num = sc.nextInt();
		boolean status = isArmsNum(num);
		if (status) {
			System.out.println("is armstrong number ");

		} else {
			System.out.println("is not armstrong number ");
		}
		System.out.println("main method ended ");

		sc.close();

	}

}
