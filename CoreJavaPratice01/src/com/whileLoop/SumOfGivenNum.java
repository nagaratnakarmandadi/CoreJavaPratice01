package com.whileLoop;

import java.util.Scanner;

public class SumOfGivenNum {
	static int findSum(int num) {
		int sum = 0;
		int r = 0;
		while (num != 0) {
			r = num % 10;
			num = num / 10;
			sum = sum + r;

		}
		return sum;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a  number ");
		int num = sc.nextInt();
		int sum = findSum(num);
		System.out.println(sum);
		System.out.println("main method ended ");
		sc.close();

	}

}
