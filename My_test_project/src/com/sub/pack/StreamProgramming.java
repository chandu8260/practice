package com.sub.pack;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamProgramming {
	public static void main(String[] args) {
		List<Employee> li = List.of(new Employee("1", "chandra", 5000, "IT"), new Employee("2", "rahul", 6000, "IT"),
				new Employee("3", "priti", 8000, "Infrastructure"), new Employee("3", "priti", 8000, "HR"));
		List<Employee> fil = li.stream().filter(i -> i.getDept().equals("HR")).toList();
		System.out.println(fil);
		List<String> names = li.stream().map(i -> i.getName()).toList();
		System.out.println(names);
		List<Employee> salary = li.stream().sorted(Comparator.comparing(Employee::getSalsry).reversed()).toList();
		System.out.println(salary);
		String empName = salary.stream().findFirst().get().getName();
		Optional<Employee> maxSal = li.stream().max(Comparator.comparing(Employee::getSalsry));
		System.out.println(maxSal.get());
		double d = li.stream().mapToDouble(i -> i.getSalsry()).sum();
		System.out.println(d);
		Map<String, Long> map = li.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
		System.out.println(map);
		Map<String, List<Employee>> map1 = li.stream().collect(Collectors.groupingBy(Employee::getDept));
		System.out.println(map1);
		Map<String, Double> map2 = li.stream()
				.collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalsry)));
		System.out.println(map2);
		Optional<Employee> x = li.stream().min(Comparator.comparing(Employee::getSalsry));
		System.out.println(x);
		//Map<String,String> y = li.stream().distinct().collect(Collectors.toMap(Employee::getId, Employee::getName));
		//System.out.println(y);
		Map<Boolean, List<Employee>> partition = li.stream()
			    .collect(Collectors.partitioningBy(e -> e.getSalsry() > 6000));
		System.out.println(partition);
		String input = "chandra kanta mahakuda";
		Map<Character,Long> ant = input.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	    System.out.println(ant);
	    String a = Arrays.stream(input.split(" ")).map(i-> new StringBuilder(i).reverse()).collect(Collectors.joining(" "));
	    System.out.println(a);
	    List<Employee> ax = li.stream().sorted(Comparator.comparing(Employee::getSalsry).thenComparing(Employee::getDept)).toList();
	System.out.println(li.stream().limit(2).toList());
	
	}

}
