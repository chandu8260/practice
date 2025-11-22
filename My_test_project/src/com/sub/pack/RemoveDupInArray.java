package com.sub.pack;

public class RemoveDupInArray {
	public static int removeDuplicatesSorted(int[] a) {
		if (a.length < 2)
			return a.length;
		int write = 1;
		for (int i = 1; i < a.length; i++) {
			if (a[i] != a[write - 1])
				a[write++] = a[i];
		}
		return write; // new length
	}

}
