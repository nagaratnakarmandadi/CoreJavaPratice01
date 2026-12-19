package com.loops;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		System.out.println("main method ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number ");
		int n = sc.nextInt();
		System.out.println("enter a numer for repeation ");
		int r = sc.nextInt();
		for (int i = 0; i <= r; i++) {
			System.out.println(n + "x" + i + "=" + n * i);
		}
		sc.close();
	}

}
