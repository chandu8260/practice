package com.sub.pack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainProject {
	public static void main(String[] args) {
		List<List<Integer>> listOfLists = new ArrayList<>();
		List<Integer> list1 = Arrays.asList(1, 2, 3);
		List<Integer> list2 = Arrays.asList(4, 5, 6);
		List<Integer> list3 = Arrays.asList(7, 8, 9);

		listOfLists.add(list1);
		listOfLists.add(list2);
		listOfLists.add(list3);
		
List<Integer> hi = listOfLists.stream().flatMap(i->i.stream()).collect(Collectors.toList());
	System.out.println(hi);
	
	
	System.out.println(hi.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList()));
	}
}
