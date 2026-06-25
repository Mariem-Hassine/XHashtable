package org.example;

import java.util.LinkedList;

public class XHashtable {

    private LinkedList<Entry>[] buckets;   // Entry( a bucket ) --> Entry --> Entry --> Entry --> Entry -->....
    private int capacity;
    private int size;
    private float loadFactor;

    private class Entry {
        String key;
        String value;
        Entry(String key, String value) { this.key = key; this.value = value; } // eq to an item in a dictionary
    }

    @SuppressWarnings("unchecked")
    public XHashtable(int size, float ex) {
        this.capacity = size;
        this.loadFactor = ex;
        this.buckets = new LinkedList[capacity];
        this.size = 0;
    }
    private long Xhashcode (String key){
         long hash = 0 ;
         for (int i = 0 ; i < key.length() ; i++) {
             hash = (int) key.charAt(i) + (hash << 6 ) + (hash << 16 ) - hash;
         } // [i] is for type char[] , .charAt(i) for String


        return hash  ;
    }

    private int hashIndex(String key) {
        return (int)(Xhashcode(key)% capacity);
    }

    public void Xadd(String k, String v) {
        int idx = hashIndex(k);
        if (buckets[idx] == null) buckets[idx] = new LinkedList<>(); // if we have no item at that index we add a linked list to preper in case fo a collion
        for (Entry e : buckets[idx]) {
            // buckets[idx] -> [Entry(k1,v1)] -> [Entry(k2,v2)] -> [Entry(k3,v3)]
            if (e.key.equals(k)) { e.value = v; return; } // overwrite existing
        }
        buckets[idx].add(new Entry(k, v));
        size++;
        //if ((float) size / capacity > loadFactor) resize();
    }

    public String Xget(String k) {
        int idx = hashIndex(k);
        if (buckets[idx] == null) return null;
        for (Entry e : buckets[idx]) if (e.key.equals(k)) return e.value;
        return null;
    }

    public void Xdelete(String k) {
        int idx = hashIndex(k);
        if (buckets[idx] == null) return;
        buckets[idx].removeIf(e -> e.key.equals(k));
        size--;
    }

    public boolean Xcontains(String k) { return Xget(k) != null; }

    public int Xsize() { return size; }

    public int getCapacity() { return capacity; } // for the Drawer

    public java.util.List<String> getBucketContents(int index) {
        java.util.List<String> result = new java.util.ArrayList<>();
        if (buckets[index] != null)
            for (Entry e : buckets[index]) result.add(e.key + "=" + e.value);
        return result;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Entry>[] oldBuckets = buckets;
        int oldCapacity = capacity;

        capacity = oldCapacity * 2;          // step 2: grow capacity FIRST
        buckets = new LinkedList[capacity];  // step 3: fresh, bigger array

        for (int i = 0; i < oldCapacity; i++) {
            if (oldBuckets[i] == null) continue;
            for (Entry e : oldBuckets[i]) {
                int newIdx = hashIndex(e.key);          // recompute with NEW capacity
                if (buckets[newIdx] == null) buckets[newIdx] = new LinkedList<>();
                buckets[newIdx].add(e);                 // move the same Entry object
            }
        }
    }
}
/*
 import java.util.*;
 public class XHashtable<T,U> {
	private Hashtable<T,U> ht ;

	public XHashtable(int size , float ex) {
		this.ht = new Hashtable<>(size,ex);
	}
	public void Xadd(T k , U v) {
		ht.put(k,v);
	}
	public U Xget(T k) {
		return ht.get(k);
	}
	public void Xdelete (T k) {
		ht.remove(k);
	}

	//Extra stuff cuz why not

	public boolean Xcontains(T k) {
	    return ht.containsKey(k);
	}

	public void Xprint() {
	    System.out.println(ht);
	}

	public int Xsize() {
	    return ht.size();
	}


}

 */

