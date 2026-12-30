package com.orange.dsa.lru;

import java.util.HashMap;
import java.util.Map;

public class LRUCacheManual {
	private static class Node {
		int key;
		int value;
		Node prev;
		Node next;

		private Node(int key, int value) {
			this.key = key;
			this.value = value;
		}
	}

	private final int capacity;
	private final Map<Integer, Node> map = new HashMap<>();

	private final Node head = new Node(0, 0);
	private final Node tail = new Node(0, 0);

	public LRUCacheManual(int capacity) {
		if (capacity <= 0) {
			throw new IllegalArgumentException("Capacity must be positive");
		}

		this.capacity = capacity;

		head.next = tail;
		tail.prev = head;
	}

	private void remove(Node node) {
		node.prev.next = node.next; // Current node's previous node's next should be the current node's next node
		node.next.prev = node.prev; // Current node's next node's previous should be the current node's previous node
	}

	private void insertAtFront(Node node) {
		node.next = head.next; // New node points to old first node
		node.prev = head; // New node points back to HEAD
		head.next.prev = node; // Old first node points back to new node
		head.next = node; // HEAD points to new node
	}

	public int get(int key) {
		if (!map.containsKey(key)) {
			return -1;
		}

		Node node = map.get(key);

		remove(node);
		insertAtFront(node);

		return node.value;
	}

	public void put(int key, int value) {
		if (map.containsKey(key)) {
			Node node = map.get(key);
			node.value = value;
			remove(node);
			insertAtFront(node);

		} else {
			if (map.size() == capacity) {
				Node lru = tail.prev;
				remove(lru);
				map.remove(lru.key);
			}

			Node node = new Node(key, value);
			map.put(key, node);
			insertAtFront(node);
		}
	}

	public void display() {
		for (Map.Entry<Integer, Node> entry : map.entrySet()) {
			System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue().value);
		}
	}

	public static void main(String[] args) {
		LRUCacheManual cache = new LRUCacheManual(3);

		cache.put(1, 100);
		cache.put(2, 200);
		cache.put(3, 300);

		cache.display();
		System.out.println();

		cache.put(4, 400);
		cache.display();
		System.out.println();

		cache.put(5, 500);
		cache.display();
		System.out.println();

		cache.put(6, 600);
		cache.display();
	}

}
