package com.arrays;

public class SumAvg {

	public static void main(String[] args) {
		int[] marks = { 80, 89, 98, 67, 78 };
		double sum = 0;
		double avg = 0;
		for (int i = 0; i < marks.length; i++) {
			sum = sum + marks[i];

		}
		avg = sum / marks.length;
		System.out.println(sum);
		System.out.println(avg);

	}

}
