package com.orange.dsa.linkedlists;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class LinkedListBuilder {
	private class Node {
		private int value;
		private Node next;

		public Node(int value) {
			this.value = value;
		}
	}

	private Node first;
	private Node last;
	private int size;

	public void addLast(int item) {
		var node = new Node(item);

		if (isEmpty())
			first = last = node;
		else
			last.next = node;
		last = node;

		size++;
	}

	public void addFirst(int item) {
		var node = new Node(item);

		if (isEmpty())
			first = last = node;
		else
			node.next = first;
		first = node;

		size++;
	}

	private boolean isEmpty() {
		return first == null;
	}

	public int indexOf(int item) {
		int index = 0;
		var current = first;
		while (current != null) {
			if (current.value == item)
				return index;
			current = current.next;
			index++;
		}
		return -1;
	}

	public boolean contains(int item) {
		return indexOf(item) != -1;
	}

	public void removeFirst() {
		if (isEmpty())
			throw new NoSuchElementException();

		if (first == last)
			first = last = null;
		else {
			var second = first.next;
			first.next = null;
			first = second;
		}

		size--;
	}

	public void removeLast() {
		if (isEmpty())
			throw new NoSuchElementException();

		if (first == last)
			first = last = null;
		else {
			var previous = getPrevious(last);
			last = previous;
			last.next = null;
		}

		size--;
	}

	private Node getPrevious(Node node) {
		var current = first;
		while (current != null) {
			if (current.next == node)
				return current;
			current = current.next;
		}
		return null;
	}

	public int size() {
		return size;
	}

	public int[] toArray() {
		int[] array = new int[size];
		var current = first;
		var index = 0;

		while (current != null) {
			array[index++] = current.value;
			current = current.next;
		}

		return array;
	}

	public void reverse() {
		if (isEmpty())
			return;

		var previous = first;
		var current = first.next;

		while (current != null) {
			var next = current.next;
			current.next = previous;
			previous = current;
			current = next;
		}

		last = first;
		last.next = null;
		first = previous;
	}

	public int getKthFromTheEnd(int k) {
		if (isEmpty())
			throw new IllegalStateException();
		var a = first;
		var b = first;
		for (int i = 0; i < k - 1; i++) {
			b = b.next;
			if (b == null)
				throw new IllegalArgumentException();
		}
		while (b != last) {
			a = a.next;
			b = b.next;
		}
		return a.value;
	}

	public static void main(String[] args) {

		var list = new LinkedListBuilder();

		// 1. addLast()
		list.addLast(10);
		list.addLast(20);
		list.addLast(30);
		list.addLast(40);

		System.out.println("1. After addLast(): " + Arrays.toString(list.toArray()));

		// 2. addFirst()
		list.addFirst(5);
		System.out.println("2. After addFirst(): " + Arrays.toString(list.toArray()));

		// 3. indexOf()
		System.out.println("3. Index of 20: " + list.indexOf(20));
		System.out.println("3. Index of 100: " + list.indexOf(100));

		// 4. contains()
		System.out.println("4. Contains 30: " + list.contains(30));
		System.out.println("4. Contains 100: " + list.contains(100));

		// 5. removeFirst()
		list.removeFirst();
		System.out.println("5. After removeFirst(): " + Arrays.toString(list.toArray()));

		// 6. removeLast()
		list.removeLast();
		System.out.println("6. After removeLast(): " + Arrays.toString(list.toArray()));

		// 7. reverse()
		list.reverse();
		System.out.println("7. After reverse(): " + Arrays.toString(list.toArray()));

		// 8. getKthFromTheEnd()
		System.out.println("8. Third node from the end: " + list.getKthFromTheEnd(3));

		// 9. toArray()
		int[] array = list.toArray();
		System.out.println("9. Array: " + Arrays.toString(array));
	}

}
