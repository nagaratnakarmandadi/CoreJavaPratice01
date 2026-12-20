package com.whileLoop;

import java.util.Scanner;

public class Palindrome {
	static int revNum(int num) {
		int rev = 0;
		int r = 0;
		while (num != 0) {
			r = num % 10;
			num = num / 10;
			rev = rev * 10 + r;
		}
		return rev;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int num = sc.nextInt();
		int rev = revNum(num);
		System.out.println(rev);
		if (rev == num) {
			System.out.println("palindrome " + rev);
		} else {
			System.out.println("not a palindrome ");
		}

		sc.close();

	}

}
