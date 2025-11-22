package com.sub.pack;

public class ArrayMinMaxNumber {
	public static void main(String[] args) {
		int a[] = {3,6,1,9,4,1,6,7,9};
		int min = a[0],max=a[0];
		for(int i=0;i<a.length ; i++) {
			int v = a[i];
			if(v<min) {
				min = a[i];
			}
			else {
				max= a[i];
			}
		}
		System.out.println(min);
		System.out.println(max);
	}

	

}
