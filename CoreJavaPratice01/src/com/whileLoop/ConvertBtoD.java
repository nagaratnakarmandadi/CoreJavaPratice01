package com.whileLoop;

import java.util.Scanner;

public class ConvertBtoD {
	static String ToConvertBinary(int num) {
		int r = 0;
		String str = "";
		while (num != 0) {
			r = num % 2;
			num = num / 2;
			str = r + " " + str;
		}

		return str;

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a nnumber ");
		int num = sc.nextInt();
		int x = 0b11001;
		System.out.println(x);
		String str = ToConvertBinary(num);
		System.out.println(str);

		sc.close();

	}

}
