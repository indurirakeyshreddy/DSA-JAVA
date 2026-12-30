package com.orange.zencode.multithreading;

public class PrintOddEven {

	private int number = 1;
	private final int MAX = 10;

	public synchronized void printOdd() {
		while (number <= MAX) {

			while (number <= MAX && number % 2 == 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}
			}

			if (number <= MAX) {
				System.out.println("Odd: " + number);
				number++;
				notifyAll();
			}
		}
	}

	public synchronized void printEven() {
		while (number <= MAX) {

			while (number <= MAX && number % 2 != 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}
			}

			if (number <= MAX) {
				System.out.println("Even: " + number);
				number++;
				notifyAll();
			}
		}
	}

	public static void main(String[] args) {

		PrintOddEven printer = new PrintOddEven();

		Thread t1 = new Thread(printer::printOdd);
		Thread t2 = new Thread(printer::printEven);

		t1.start();
		t2.start();
	}
}
