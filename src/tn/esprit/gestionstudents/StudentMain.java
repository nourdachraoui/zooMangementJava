package tn.esprit.gestionstudents;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StudentMain {

    public static void main(String[] args) {
        StudentManagement management = new StudentManagement();

        List<Student> students = new ArrayList<>(Arrays.asList(
                new Student(3, "Nour", 24),
                new Student(1, "Ahmed", 19),
                new Student(4, "Sara", 22),
                new Student(2, "Youssef", 20)
        ));

        System.out.println("--- All students ---");
        management.displayStudents(
                students,
                student -> System.out.println(student)
        );

        System.out.println("\n--- Students older than 20 ---");
        management.displayStudentsByFilter(
                students,
                student -> student.getAge() > 20,
                student -> System.out.println(student)
        );

        System.out.println("\n--- Student names ---");
        String names = management.returnStudentsNames(
                students,
                student -> student.getName()
        );
        System.out.println(names);

        System.out.println("\n--- Create a student ---");
        Student created = management.createStudent(
                () -> new Student(5, "Lina", 21)
        );
        System.out.println(created);
        students.add(created);

        System.out.println("\n--- Sorted by id ---");
        List<Student> sorted = management.sortStudentsById(
                students,
                Comparator.comparingInt(Student::getId)
        );
        management.displayStudents(sorted, System.out::println);

        System.out.println("\n--- Original list order ---");
        management.displayStudents(students, System.out::println);

        System.out.println("\n--- Convert to stream ---");
        long count = management.convertToStream(students).count();
        System.out.println("Number of students: " + count);
    }
}