package com.arrays;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array");
		int size = sc.nextInt();
		int[] num = new int[size];
		System.out.println("to representatio  array");
		for (int i = 0; i < size; i++) {
			num[i] = sc.nextInt();
		}
		System.out.println("prime number are ");
		for (int i = 0; i < size; i++) {
			boolean flag = true;
			if (num[i] == 0 || num[i] == 1) {
				flag = false;
			}
			for (int j = 2; j < num[i]; j++) {
				if (num[i] % j == 0) {
					flag = false;
					break;
				}
			}
			if (flag) {
				System.out.print(num[i] + " ");
			}

		}
		sc.close();
	}

}
