package com.arrays;

public class JaggedArray {

	public static void main(String[] args) {
		String[][] names = { { "balaji", "rupesh", "chandu" }, { "karthik", "prasad", "lohit" },
				{ "mohan", "siva", "sai" } };
		for (int i = 0; i < names.length; i++) {
			for (int j = 0; j < names[i].length; j++) {
				System.out.print(names[i][j] + " /");
			}
			System.out.println();
		}

	}

}
