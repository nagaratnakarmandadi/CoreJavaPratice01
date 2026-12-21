package com.arrays;

public class Array2D {

	public static void main(String[] args) {
		int[][] num = new int[3][3];
		num[0][0] = 100;
		num[1][1] = 200;
		num[2][2] = 300;
		for (int i = 0; i < num.length; i++) {
			for (int j = 0; j < num.length; j++) {
				System.out.print(num[i][j] + " ");
			}
			System.out.println();
		}

	}

}
