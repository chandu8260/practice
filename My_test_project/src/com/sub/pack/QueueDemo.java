package com.sub.pack;
import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        // adding elements
        queue.offer("A");
        queue.offer("B");
        queue.offer("C");

        System.out.println("Queue: " + queue);

        // remove element
        System.out.println("Removed: " + queue.poll());   // A

        // check first element
        System.out.println("Head: " + queue.peek());      // B

        System.out.println("Final Queue: " + queue);
    }
}
