package levels;

import models.Teacher;
import utils.Data;

import java.util.List;
import java.util.stream.Collectors;

public class Level2 {

    public static void main(String[] args) {
        List<Teacher> teachers = Data.employees();

        // 1: Count teachers whose names start with n.
        long nbr = teachers.stream()
                .filter(t -> t.getName().startsWith("n"))
                .count();

        System.out.println("--- 1: Names starting with n ---");
        System.out.println("Number: " + nbr);

        // 2: Sum all salaries.
        long sum = teachers.stream()
                .mapToInt(Teacher::getSalary)
                .asLongStream()
                .sum();

        System.out.println("\n--- 2: Total salaries ---");
        System.out.println("Sum: " + sum);

        // 3: Average salary for names starting with s.
        double average = teachers.stream()
                .filter(t -> t.getName().startsWith("s"))
                .mapToInt(Teacher::getSalary)
                .average()
                .orElse(0.0);

        System.out.println("\n--- 3: Average salary for names starting with s ---");
        System.out.println("Average: " + average);

        // 4: Collect all teachers into a list.
        List<Teacher> teachers1 = teachers.stream()
                .collect(Collectors.toList());

        System.out.println("\n--- 4: All teachers ---");
        teachers1.forEach(System.out::println);

        // 5: Collect teachers whose names start with s.
        List<Teacher> teachers2 = teachers.stream()
                .filter(t -> t.getName().startsWith("s"))
                .collect(Collectors.toList());

        System.out.println("\n--- 5: Names starting with s ---");
        teachers2.forEach(System.out::println);

        // 6: Check whether at least one salary exceeds 100000.
        boolean test = teachers.stream()
                .anyMatch(t -> t.getSalary() > 100000);

        System.out.println("\n--- 6: At least one salary > 100000 ---");
        System.out.println(test);

        // 7: First teacher whose name starts with g - first way.
        System.out.println("\n--- 7: First name starting with g - first way ---");

        teachers.stream()
                .filter(t -> t.getName().startsWith("g"))
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No teacher found.")
                );

        // 7: Same result using limit.
        System.out.println("\n--- 7: First name starting with g - second way ---");

        teachers.stream()
                .filter(t -> t.getName().startsWith("g"))
                .limit(1)
                .forEach(System.out::println);

        // 8: Skip the first matching teacher and display the second.
        System.out.println("\n--- 8: Second name starting with s ---");

        teachers.stream()
                .filter(t -> t.getName().startsWith("s"))
                .skip(1)
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No second teacher found.")
                );
    }
}