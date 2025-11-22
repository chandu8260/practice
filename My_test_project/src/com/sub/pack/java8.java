package com.sub.pack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class java8 {
	public static void main(String[] args) {

		List<Employee> li = List.of(new Employee("1", "chandra", 5000,"IT"), new Employee("2", "rahul", 6000,"IT"),
				new Employee("3", "priti", 8000,"Infrastructure"), new Employee("3", "priti", 8000,"HR"));
		List<Employee> li2 = List.of(new Employee("1", "chandra", 5000,"IT"), new Employee("2", "rahul", 6000,"Infrastructure"),
				new Employee("3", "priti", 8000,"HR"), new Employee("3", "priti", 8000,"IT"));
		List<List<Employee>> li1 = new ArrayList<>();
		li1.add(li);
		li1.add(li2);
		boolean a = li.stream().allMatch(i -> i.getId().equals("1"));
		boolean b = li.stream().anyMatch(n -> n.getName().equals("chandra"));
		long count = li.stream().count();
		List<Employee> x = li.stream().distinct().collect(Collectors.toList());
		List<Employee> y = li.stream().dropWhile(i -> i.getId().equals("2")).collect(Collectors.toList());
		List<Employee> z = li.stream().filter(i -> i.getId().equals("3")).toList();
		Optional<Employee> c = li.stream().findAny();
		Optional<Employee> d = li.stream().findFirst();
		List<Employee> e = li1.stream().flatMap(i -> i.stream()).collect(Collectors.toList());
		// li.stream().forEach(System.out::println);
		// li.stream().peek(n->System.out.println(n));
		List<Employee> f = li.stream().limit(1).toList();
		List<String> g = li.stream().map(i -> i.getName().concat("hi")).collect(Collectors.toList());
		double h = li.stream().mapToDouble(i -> i.getSalsry() * 2).sum();
		Optional<Employee> i = li.stream().min(Comparator.comparingDouble(j -> j.getSalsry()));
		Optional<Employee> k = li.stream().max(Comparator.comparingDouble(j -> j.getSalsry()));
		List<Employee> l = li.stream().skip(3).toList();
		boolean m = li.stream().noneMatch(n -> n.getId().equals("5"));
		// List<Employee> n =li.stream().sorted().collect(Collectors.toList());
		List<Integer> intList = List.of(4, 8, 2, 5, 3);
		List<Integer> intList1 = intList.stream().sorted().collect(Collectors.toList());
		List<Integer> intList2 = intList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		List<String> names = Arrays.asList("John", "Alice", "Bob", "Emma");
		List<String> namesNames = names.stream().sorted().collect(Collectors.toList());
		List<String> namesNames1 = names.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		String n = "my name is chandra";
		String n1 = Arrays.stream(n.split(" ")).map(word -> new StringBuilder(word).reverse())
				.collect(Collectors.joining(" "));
		List<Employee> lii = li.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
		System.out.println(lii);
		List<String> strings = Arrays.asList("apple", "banana", "cherry", "date", "grapefruit");
		Optional<String> longestString = strings.stream().max(Comparator.comparingInt(wewe->wewe.length()));
		System.out.println(longestString.get());
		OptionalDouble od = li.stream().mapToDouble(Employee::getSalsry).average();
		System.out.println(od);
		List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
		List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);
		List<Integer> mergedList = Stream.concat(list1.stream(), list2.stream()).sorted().collect(Collectors.toList());
		System.out.println(mergedList);
		List<Integer> list11 = Arrays.asList(1, 2, 3, 4, 5);
		List<Integer> list22 = Arrays.asList(3, 4, 5, 6, 7);
		List<Integer> intersection = list11.stream().filter(list22::contains).collect(Collectors.toList());
		List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
		Map<String, Long> wordFrequency = words.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		String we = "aaggggwerrrqiiiiiiiii";
		Map<Character, Long> wordFrequency1 =we.chars().mapToObj(ii->(char)ii).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		li.stream().mapToDouble(iii->iii.getSalsry()).average();
		
		System.out.println(wordFrequency1);
		
		
		
	}

}
