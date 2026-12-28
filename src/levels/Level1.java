package levels;

import models.Subject;
import models.Teacher;
import utils.Data;

import java.util.Comparator;
import java.util.List;

public class Level1 {

    public static void main(String[] args) {
        List<Teacher> teachers = Data.employees();

        System.out.println("--- 1: All teachers ---");
        teachers.stream()
                .forEach(System.out::println);

        System.out.println("\n--- 2: Names starting with n ---");
        teachers.stream()
                .filter(t -> t.getName().startsWith("n"))
                .forEach(System.out::println);

        System.out.println("\n--- 3: Names starting with n and salary > 100000 ---");
        teachers.stream()
                .filter(t -> t.getName().startsWith("n"))
                .filter(t -> t.getSalary() > 100000)
                .forEach(System.out::println);

        System.out.println("\n--- 4: Unique JAVA teachers sorted by salary ---");
        teachers.stream()
                .filter(t -> t.getSubject() == Subject.JAVA)
                .distinct()
                .sorted(Comparator.comparingInt(Teacher::getSalary))
                .forEach(System.out::println);

        System.out.println("\n--- 5: Names with salary > 60000 - first way ---");
        teachers.stream()
                .filter(t -> t.getSalary() > 60000)
                .forEach(t -> System.out.println(t.getName()));

        System.out.println("\n--- 5: Names with salary > 60000 - second way ---");
        teachers.stream()
                .filter(t -> t.getSalary() > 60000)
                .map(Teacher::getName)
                .forEach(System.out::println);

        System.out.println("\n--- 6: Add 200 to teachers starting with m ---");

        teachers.stream()
                .filter(t -> t.getName().startsWith("m"))
                .forEach(t -> t.setSalary(t.getSalary() + 200));

        System.out.println("--- Highest salary among all teachers ---");
        teachers.stream()
                .max(Comparator.comparingInt(Teacher::getSalary))
                .ifPresent(System.out::println);
    }
}