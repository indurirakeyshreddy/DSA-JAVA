
package com.orange.dsa.hashmap;

import java.util.Arrays;
import java.util.LinkedList;

public class HashMapAdvancedBuilder {

	private static final int INITIAL_CAPACITY = 16;
	private static final double LOAD_FACTOR = 0.75;

	private class Entry {
		private int key;
		private String value;

		public Entry(int key, String value) {
			this.key = key;
			this.value = value;
		}

		@Override
		public String toString() {
			return key + "=" + value;
		}
	}

	private LinkedList<Entry>[] entries;
	private int count;
	private int threshold;

	@SuppressWarnings("unchecked")
	public HashMapAdvancedBuilder() {
		entries = new LinkedList[INITIAL_CAPACITY];
		threshold = (int) (INITIAL_CAPACITY * LOAD_FACTOR);
	}

	public void put(int key, String value) {
		var entry = getEntry(key);

		if (entry != null) {
			entry.value = value;
			return;
		}

		getOrCreateBucket(key).add(new Entry(key, value));
		count++;

		if (count > threshold)
			resize();
	}

	public String get(int key) {
		var entry = getEntry(key);
		return entry != null ? entry.value : null;
	}

	public void remove(int key) {
		var entry = getEntry(key);

		if (entry == null)
			return;

		getBucket(key).remove(entry);
		count--;
	}

	public int size() {
		return count;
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
				if (entry.key == key)
					return entry;
			}
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private void resize() {
		var oldEntries = entries;

		entries = new LinkedList[oldEntries.length * 2];
		threshold = (int) (entries.length * LOAD_FACTOR);

		for (var bucket : oldEntries) {
			if (bucket != null) {
				for (var entry : bucket) {
					getOrCreateBucket(entry.key).add(entry);
				}
			}
		}
	}

	@Override
	public String toString() {
		return Arrays.toString(entries);
	}

	public static void main(String[] args) {

		var map = new HashMapAdvancedBuilder();

		System.out.println("Inserting entries...");

		for (int i = 1; i <= 13; i++)
			map.put(i, "Value" + i);

		System.out.println("Size: " + map.size());
		System.out.println("HashMap: " + map);

		// Retrieve values
		System.out.println("\nRetrieving values...");
		System.out.println("Key 5: " + map.get(5));

		// Update existing key
		System.out.println("\nUpdating key 5...");
		map.put(5, "Updated Value");
		System.out.println("Updated value: " + map.get(5));

		// Remove an entry
		System.out.println("\nRemoving key 5...");
		map.remove(5);
		System.out.println("Value after removal: " + map.get(5));

		System.out.println("Final size: " + map.size());
	}
	
}
