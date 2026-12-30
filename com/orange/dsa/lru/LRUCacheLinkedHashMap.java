package com.orange.dsa.lru;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheLinkedHashMap {
	private final int capacity;

	public LRUCacheLinkedHashMap(int capacity) {
		this.capacity = capacity;
	}

	private final LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>(16, 0.75f, true) {
		@Override
		protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
			return size() > capacity;
		}
	};

	public int get(int key) {
		return map.getOrDefault(key, -1);
	}

	public void put(int key, int value) {
		map.put(key, value);
	}

	public void display() {
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
		}
	}

	public static void main(String[] args) {
		LRUCacheLinkedHashMap cache = new LRUCacheLinkedHashMap(3);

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

/*
 * 
 * LinkedHashMap constructor parameters: 
 * 1. 16 → Initial capacity.
 * 2. 0.75f → Load factor. 
 * 3. true → Maintains entries in access order instead of insertion order.
 * 
 * What is access order? 
 * Whenever an existing entry is accessed using get() or
 * updated using put(), it moves to the most recently used position.
 * 
 * What is true in the constructor? 
 * The third parameter true enables
 * access-order mode, which maintains entries from least recently accessed to
 * most recently accessed. This helps implement an LRU Cache.
 * 
 * Secrets of Anonymous Classes in Java: 
 * 1. Extending a Class: An anonymous class can extend a class using the 
 * new keyword without explicitly declaring extends. 
 * Java implicitly creates a subclass and instantiates its object.
 * 
 * 2. Implementing an Interface: We cannot directly instantiate an interface
 * using the new keyword. However, Anonymous class syntax is an exception
 * because Java creates an implementation class and instantiates that class.
 * 
 */