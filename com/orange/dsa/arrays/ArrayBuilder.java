package com.orange.dsa.arrays;

public class ArrayBuilder {
	private int[] items;
	private int count;

	public ArrayBuilder(int size) {
		items = new int[size];
	}

	public void add(int item) {
		if (items.length == count) {
			int[] newItems = new int[count * 2];

			for (int i = 0; i < count; i++)
				newItems[i] = items[i];

			items = newItems;
		}

		items[count++] = item;
	}

	public void remove(int index) {
		if (index < 0 || index >= count)
			throw new IllegalArgumentException();

		for (int i = index; i < count; i++)
			items[i] = items[i + 1];

		count--;
	}

	public int indexOf(int item) {
		for (int i = 0; i < count; i++)
			if (items[i] == item)
				return i;

		return -1;
	}

	public void print() {
		for (int i = 0; i < count; i++)
			System.out.println(items[i]);
	}

	public static void main(String[] args) {
		ArrayBuilder numbers = new ArrayBuilder(3);

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);

		numbers.print();

		numbers.remove(1);

		numbers.print();

		System.out.println(numbers.indexOf(30));
		System.out.println(numbers.indexOf(100));
	}

}
