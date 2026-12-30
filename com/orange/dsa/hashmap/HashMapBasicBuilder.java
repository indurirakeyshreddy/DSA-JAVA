package com.orange.dsa.hashmap;

import java.util.LinkedList;

public class HashMapBasicBuilder {
	private class Entry {
		private int key;
		private String value;

		public Entry(int key, String value) {
			this.key = key;
			this.value = value;
		}
	}

	@SuppressWarnings("unchecked")
	private LinkedList<Entry>[] entries = new LinkedList[16];

	public void put(int key, String value) {
		var entry = getEntry(key);
		if (entry != null) {
			entry.value = value;
			return;
		}

		getOrCreateBucket(key).add(new Entry(key, value));
	}

	public String get(int key) {
		var entry = getEntry(key);
		return entry != null ? entry.value : null;
	}

	public void remove(int key) {
		var entry = getEntry(key);
		
		if (entry == null)
			throw new IllegalStateException();

		getBucket(key).remove(entry);
	}

	private int hash(int key) {
		return Math.floorMod(key, entries.length);
	}

	private LinkedList<Entry> getBucket(int key) {
		return entries[hash(key)];
	}

	private LinkedList<Entry> getOrCreateBucket(int key) {
		var index = hash(key);
		var bucket = entries[index];

		if (bucket == null) {
			bucket = new LinkedList<>();
			entries[index] = bucket;
		}

		return bucket;
	}

	private Entry getEntry(int key) {
		var bucket = getBucket(key);
		if (bucket != null) {
			for (var entry : bucket) {
				if (entry.key == key) {
					return entry;
				}
			}
		}
		return null;
	}

	public static void main(String[] args) {

		var map = new HashMapBasicBuilder();

		// Insert entries
		System.out.println("Inserting entries...");
		map.put(10, "Rakesh");
		map.put(26, "Ram");
		map.put(42, "Krishna");
		map.put(5, "Shankar");

		// Retrieve values
		System.out.println("\nRetrieving values...");
		System.out.println("Key 10: " + map.get(10));
		System.out.println("Key 26: " + map.get(26));
		System.out.println("Key 42: " + map.get(42));
		System.out.println("Key 5: " + map.get(5));

		// Update existing key
		System.out.println("\nUpdating key 10... Rakesh to Kiran");
		map.put(10, "Kiran");
		System.out.println("Updated value: " + map.get(10));

		// Remove an entry
		System.out.println("\nRemoving key 26... Ram");
		map.remove(26);
		System.out.println("Value after removal: " + map.get(26));

	}
}
