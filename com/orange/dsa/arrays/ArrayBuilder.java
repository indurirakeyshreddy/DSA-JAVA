package com.orange.dsa.arrays;

public class ArrayBuilder {
	private int[] items;
	private int count;

	public ArrayBuilder(int size) {
		items = new int[size];
	}

	public void insert(int item) {
		if (items.length == count) {
			int[] newItems = new int[count * 2];

			for (int i = 0; i < count; i++)
				newItems[i] = items[i];

			items = newItems;
		}

		items[count++] = item;
	}

	public void removeAt(int index) {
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

		numbers.insert(10);
		numbers.insert(20);
		numbers.insert(30);
		numbers.insert(40);

		numbers.print();

		numbers.removeAt(1);

		numbers.print();

		System.out.println(numbers.indexOf(30));
		System.out.println(numbers.indexOf(100));
	}

}
