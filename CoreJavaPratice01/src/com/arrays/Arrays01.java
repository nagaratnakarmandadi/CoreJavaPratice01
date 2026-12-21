package com.arrays;

public class Arrays01 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] num = new int[5];
		num[0] = 101;
		num[1] = 102;
		num[2] = 103;
		num[3] = 104;
		num[4] = 105;
		for (int i = 0; i < num.length; i++) {
			System.out.println(num[i]);
		}
		String[] str = new String[5];
		str[0] = "kiran";
		str[1] = "naga";
		str[2] = "mahi";
		str[3] = "chandu";
		for (int i = 0; i < str.length; i++) {
			System.out.println(str[i]);
		}

	}

}
