package levels;

import models.Subject;
import models.Teacher;
import utils.Data;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Level3 {

    public static void main(String[] args) {
        List<Teacher> teachers = Data.employees();

        // 1: Uppercase names separated by #.
        String names = teachers.stream()
                .map(t -> t.getName().toUpperCase(Locale.ROOT))
                .collect(Collectors.joining("#"));

        System.out.println("--- 1: Uppercase names ---");
        System.out.println(names);

        // 2: Set of JAVA teachers with salaries greater than 80000.
        Set<Teacher> teachers1 = teachers.stream()
                .filter(t -> t.getSubject() == Subject.JAVA)
                .filter(t -> t.getSalary() > 80000)
                .collect(Collectors.toSet());

        System.out.println("\n--- 2: JAVA teachers with salary > 80000 ---");
        teachers1.forEach(System.out::println);

        // 3: TreeSet sorted by name, then by salary.
        TreeSet<Teacher> teachers2 = teachers.stream()
                .collect(Collectors.toCollection(
                        () -> new TreeSet<>(
                                Comparator.comparing(Teacher::getName)
                                        .thenComparingInt(Teacher::getSalary)
                        )
                ));

        System.out.println("\n--- 3: Sorted by name and salary ---");
        teachers2.forEach(System.out::println);

        // 4: Group teachers by subject.
        // The key must be Subject, not Integer as in the starter.
        Map<Subject, List<Teacher>> map = teachers.stream()
                .collect(Collectors.groupingBy(
                        Teacher::getSubject,
                        () -> new TreeMap<Subject, List<Teacher>>(),
                        Collectors.toList()
                ));

        System.out.println("\n--- 4: Teachers grouped by subject ---");
        map.forEach((subject, group) ->
                System.out.println(subject + " -> " + group)
        );

        // 5: Group names by salary.
        Map<Integer, String> map1 = teachers.stream()
                .collect(Collectors.groupingBy(
                        Teacher::getSalary,
                        () -> new TreeMap<Integer, String>(),
                        Collectors.mapping(
                                Teacher::getName,
                                Collectors.joining(", ")
                        )
                ));

        System.out.println("\n--- 5: Names grouped by salary ---");
        map1.forEach((salary, teacherNames) ->
                System.out.println(salary + " -> " + teacherNames)
        );

        // 6: Display teacher names for each subject.
        System.out.println("\n--- 6: Teacher names by subject ---");

        map.forEach((subject, group) -> {
            String teacherNames = group.stream()
                    .map(Teacher::getName)
                    .collect(Collectors.joining(", "));

            System.out.println(subject + " -> " + teacherNames);
        });
    }
}