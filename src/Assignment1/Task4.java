package Assignment1;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4 {

    public static void main(String[] args) {
        System.out.println("===== Task 4: ConcurrentLinkedQueue =====");

        ConcurrentLinkedQueue<String> requests = new ConcurrentLinkedQueue<>();
        requests.offer("REQ1: S1 ADD CS1");
        requests.offer("REQ2: S2 DROP CS3");
        requests.offer("REQ3: S3 ADD CS4");
        requests.offer("REQ4: S4 UPDATE CS2");
        requests.offer("REQ5: S5 ADD CS5");

        System.out.println("First request waiting: " + requests.peek());

        while (!requests.isEmpty()) {
            System.out.println("Processing -> " + requests.poll());
        }

        System.out.println("Queue empty? " + requests.isEmpty());
        System.out.println("peek() on empty queue: " + requests.peek());
    }
}