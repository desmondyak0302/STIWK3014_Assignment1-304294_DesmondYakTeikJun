package Assignment1;

import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

public class Task2 {
    static String[] courses = {"CS1", "CS2", "CS3", "CS4", "CS5"};

    public static void main(String[] args) {
        System.out.println("===== Task 2: Concurrent Set =====");

        Set<String> courseCodes = new ConcurrentSkipListSet<>();

        for (String code : courses) {
            courseCodes.add(code);
        }

        System.out.println("Add duplicate CS1: " + courseCodes.add("CS1"));
        System.out.println("Add duplicate CS4: " + courseCodes.add("CS4"));

        System.out.println("Unique course codes: " + courseCodes);
        System.out.println("Total unique courses: " + courseCodes.size());

        System.out.println("Does CS3 exist? " + courseCodes.contains("CS3"));
        System.out.println("Does CS9 exist? " + courseCodes.contains("CS9"));

        System.out.println("Remove CS5: " + courseCodes.remove("CS5"));
        System.out.println("Course codes after removal: " + courseCodes);
        System.out.println("Total unique courses: " + courseCodes.size());
    }
}