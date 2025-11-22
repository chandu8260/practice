package com.sub.pack;

import java.util.HashSet;
import java.util.Set;

public class FindDupInArray {
	public static Set<Integer> findDuplicates(int[] a){
	    Set<Integer> seen = new HashSet<>();
	    Set<Integer> dup = new HashSet<>();
	    for (int v : a) {
	        if (!seen.add(v)) 
	        	dup.add(v);
	    }
	    return dup;
	}

}
