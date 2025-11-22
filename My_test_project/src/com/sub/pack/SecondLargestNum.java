package com.sub.pack;

public class SecondLargestNum {
	public static Integer secondLargest(int[] a){
	    if (a.length < 2) return null;
	    Integer max = null, second = null;
	    for (int v : a){
	        if (max == null || v > max) { second = max; max = v; }
	        else if (v != max && (second == null || v > second)) second = v;
	    }
	    return second;
	}

}
