package com.sub.pack;

import java.util.Iterator;
import java.util.LinkedList;

public class LL {
	public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("A");
        list.add("B");
        list.add("C");
        list.addFirst("Start");
        list.addLast("End");

        System.out.println("List: " + list);

        list.remove("B");
        list.removeFirst();

        System.out.println("After removal: " + list);

        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        Iterator<String> it = list.iterator();
        while(it.hasNext()) {
            System.out.println("Iterate: " + it.next());
        }
	}

}
