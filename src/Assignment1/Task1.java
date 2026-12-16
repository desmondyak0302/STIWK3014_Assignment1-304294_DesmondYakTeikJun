package Assignment1;

import java.util.concurrent.CopyOnWriteArrayList;
public class Task1 {
    static String[] courses = {"CS1", "CS2", "CS3", "CS4", "CS5"};

    public static void main(String[] args) {
        System.out.println(" Task 1: CopyOnWriteArrayList ");

        CopyOnWriteArrayList<String> register = new CopyOnWriteArrayList<>();

        for (int i = 1; i <= 50; i++) {
            String student = "S" + i;
            String course = courses[i % courses.length];
            register.add(student + " - " + course);
        }


        System.out.println("All registration records:");
        for (String record : register) {
            System.out.println(" " + record);
        }


        System.out.println("Total registration requests: " + register.size());

        System.out.println("Does \"S1 - CS2\" exist? " + register.contains("S1 - CS2"));
        System.out.println("Does \"S1 - CS1\" exist? " + register.contains("S1 - CS1"));

        System.out.println("Record at index 10: " + register.get(10));
    }
}
