package Assignment1;
import java.util.concurrent.ConcurrentHashMap;
public class Task5 {

    public static void main(String[] args) {
        System.out.println("===== Task 5: Parallel Stream Analysis =====");

        ConcurrentHashMap<String, String> studentCourse = Task3.createRegistrations();
        System.out.println("Records loaded from Task 3: " + studentCourse.size());

        System.out.println("Threads used during processing:");
        studentCourse.entrySet().parallelStream().forEach(e ->
                System.out.println(" " + Thread.currentThread().getName()
                        + " processed " + e.getKey() + " -> " + e.getValue()));

        System.out.println("Number of students per course:");
        String mostPopular = "";
        long max = 0;
        for (String course : Task3.courses) {
            long count = studentCourse.values().parallelStream()
                    .filter(c -> c.equals(course))
                    .count();
            System.out.println(" " + course + ": " + count + " students");

            if (count > max) {
                max = count;
                mostPopular = course;
            }
        }
        System.out.println("Most popular course: " + mostPopular + " (" + max + " students)");
    }
}
