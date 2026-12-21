package com.arrays;

public class MaxMin {

	public static void main(String[] args) {
		int[] num = { 21, 32, 43, 54, -13, -45 };
		int min = num[0];
		int max = num[0];
		for (int i = 0; i < num.length; i++) {
			if (num[i] < min) {
				min = num[i];
			} else if (num[i] > max) {
				max = num[i];
			}
		}
		System.out.println(min);
		System.out.println(max);
	}

}
