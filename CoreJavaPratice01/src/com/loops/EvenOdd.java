package com.loops;

public class EvenOdd {

	public static void main(String[] args) {
		System.out.println("main menthod started");
		System.out.println("even numbers ");
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println("even " + i);
			}

		}
		System.out.println("odd numbers ");
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 1 && i != 0) {
				System.out.println("odd" + i);
			}
		}
		System.out.println("main method ended");
	}

}
