package com.loops;

public class Loops19 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started");
		for (int i = 0; i <= 10; i++) {
			System.out.println("hello  " + i);
			Thread.sleep(1000);
		}
		System.out.println("main method ended");

	}

}
