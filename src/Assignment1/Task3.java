package Assignment1;

import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class Task3 {
    static String[] courses = {"CS1", "CS2", "CS3", "CS4", "CS5"};

    public static ConcurrentHashMap<String, String> createRegistrations() {
        ConcurrentHashMap<String, String> studentCourse = new ConcurrentHashMap<>();
        for (int i = 1; i <= 50; i++) {
            String student = "S" + i;
            // every 3rd student takes CS1, so CS1 becomes the most popular course
            String course = (i % 3 == 0) ? "CS1" : courses[i % courses.length];
            studentCourse.put(student, course);
        }
        return studentCourse;
    }

    public static void main(String[] args) {
        System.out.println("===== Task 3: ConcurrentHashMap =====");

        ConcurrentHashMap<String, String> studentCourse = createRegistrations();
        System.out.println("Records added: " + studentCourse.size());

        System.out.println("Course of S10: " + studentCourse.get("S10"));

        studentCourse.replace("S10", "CS4");
        System.out.println("After replace(), course of S10: " + studentCourse.get("S10"));

        System.out.println("Does S20 exist? " + studentCourse.containsKey("S20"));
        System.out.println("Does S99 exist? " + studentCourse.containsKey("S99"));

        System.out.println("Removed S50 (was " + studentCourse.remove("S50") + ")");
        System.out.println("Does S50 exist now? " + studentCourse.containsKey("S50"));

        System.out.println("All registrations (" + studentCourse.size() + "):");
        TreeMap<Integer, String> sorted = new TreeMap<>();
        studentCourse.forEach((id, course) -> sorted.put(Integer.parseInt(id.substring(1)), course));
        sorted.forEach((num, course) -> System.out.println(" S" + num + " -> " + course));
    }
}

