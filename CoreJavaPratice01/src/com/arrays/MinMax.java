package com.arrays;

public class MinMax {

	public static void main(String[] args) {
		int[] num = { 12, 33, 56, 7565, 878, -90, 456, -567 };
		int min = num[0];
		int max = num[0];
		for (int n : num) {
			if (n < min) {
				min = n;
			} else if (n > max) {
				max = n;

			}
		}
		System.out.println("minimum number is =" + min);
		System.out.println("maximum number is =" + max);

	}

}
