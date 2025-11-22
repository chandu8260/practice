package com.sub.pack;

public class ReverseArray {
	public static void main(String[] args) {
		int a[] = { 3, 6, 1, 9, 4, 1, 6, 7, 9 };
		int i = 0;
		int j = a.length - 1;
		while (i < j) {
			int t = a[i];
			a[i++] = a[j];
			a[j--] = t;
		}
		for (int x : a) {
			System.out.println(x);
		}
	}
}
