package com.orange.dsa.stacks;

import java.util.Arrays;

public class StackWithArrayBuilder {
	private final int[] items;
	private int count;

	public StackWithArrayBuilder(int capacity) {
		if (capacity <= 0) {
			throw new IllegalArgumentException("Capacity must be positive");
		}
		this.items = new int[capacity];
	}

	public void push(int item) {
		if (count == items.length)
			throw new StackOverflowError();
		items[count++] = item;
	}

	public int pop() {
		if (count == 0)
			throw new IllegalStateException();
		return items[--count];
	}

	public int peek() {
		if (count == 0)
			throw new IllegalStateException();
		return items[count - 1];
	}

	@Override
	public String toString() {
		var content = Arrays.copyOfRange(items, 0, count);
		return Arrays.toString(content);
		
//		return Arrays.toString(items);
	}

	public static void main(String[] args) {
		var stack = new StackWithArrayBuilder(5);
		stack.push(10);
		stack.push(20);
		stack.push(30);

		System.out.println("full stack: " + stack);
		System.out.println();
		
		System.out.println("peek: " + stack.peek());
		System.out.println("after peek: " + stack);
		System.out.println();
		
		System.out.println("pop: " + stack.pop());
		System.out.println("after pop: " + stack);
	}

}

/*
 * push(): Adds an element to the top of the stack. 
 * pop(): Removes and returns the top element from the stack. 
 * peek(): Returns the top element without removing it. 
 * toString(): Returns a string representation of the elements currently in the stack.
 */
