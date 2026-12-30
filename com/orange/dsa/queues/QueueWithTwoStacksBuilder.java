package com.orange.dsa.queues;

import java.util.Stack;

public class QueueWithTwoStacksBuilder {

	private final Stack<Integer> stack1 = new Stack<>();
	private final Stack<Integer> stack2 = new Stack<>();

	public boolean isEmpty() {
		return stack1.isEmpty() && stack2.isEmpty();
	}

	private void moveStack1ToStack2() {
		if (stack2.isEmpty()) {
			while (!stack1.isEmpty()) {
				stack2.push(stack1.pop());
			}
		}
	}

	// Adds an element to the rear of the queue
	public void enqueue(int item) {
		stack1.push(item);
	}

	// Removes and returns the front element
	public int dequeue() {
		if (isEmpty()) {
			throw new IllegalStateException("Queue is empty");
		}

		moveStack1ToStack2();
		return stack2.pop();
	}

	// Returns the front element without removing it
	public int peek() {
		if (isEmpty()) {
			throw new IllegalStateException("Queue is empty");
		}

		moveStack1ToStack2();
		return stack2.peek();
	}

	// Displays elements from front to rear
	public void display() {
		for (int i = stack2.size() - 1; i >= 0; i--) {
			System.out.print(stack2.get(i) + " ");
		}

		for (int i = 0; i < stack1.size(); i++) {
			System.out.print(stack1.get(i) + " ");
		}

		System.out.println();
	}

	public static void main(String[] args) {
		QueueWithTwoStacksBuilder queue = new QueueWithTwoStacksBuilder();

		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);

		System.out.println("Peek: " + queue.peek());
		System.out.println("Dequeue: " + queue.dequeue());
		queue.display();

		System.out.println();

		queue.enqueue(40);
		queue.display();

		System.out.println();

		System.out.println("Dequeue: " + queue.dequeue());
		queue.display();
	}
}


/*

Method Descriptions
enqueue(): Adds an element to the rear of the queue.
dequeue(): Removes and returns the front element.
peek(): Returns the front element without removing it.
isEmpty(): Checks whether the queue is empty.
moveStack1ToStack2(): Transfers elements when stack2 is empty.
display(): Displays all elements from front to rear.

Runtime Complexity
enqueue() - O(1)
dequeue() - O(1) amortized
peek() - O(1) amortized
isEmpty() - O(1)
moveStack1ToStack2() - O(n) worst case
display() - O(n)
Space Complexity: O(n).

Key Interview Points
Queue follows FIFO (First In, First Out).
Stack follows LIFO (Last In, First Out).
Two stacks are used to implement FIFO behavior.
Elements are transferred to stack2 only when it is empty.
Each element is transferred at most once, giving O(1) amortized time complexity for enqueue and dequeue.
 */
