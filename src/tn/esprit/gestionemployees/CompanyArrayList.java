package tn.esprit.gestionemployees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;

public class CompanyArrayList implements IGestion<Employee> {

    private final ArrayList<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    @Override
    public boolean searchEmployee(String name) {
        for (Employee employee : employees) {
            if (Objects.equals(employee.getLastName(), name)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean searchEmployee(Employee employee) {
        return employees.contains(employee);
    }

    @Override
    public void deleteEmployee(Employee employee) {
        employees.remove(employee);
    }

    @Override
    public void displayEmployee() {
        if (employees.isEmpty()) {
            System.out.println("No employees.");
            return;
        }

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    @Override
    public void sortEmployeeById() {
        Collections.sort(employees);
    }

    @Override
    public void sortEmployeeByDepartementNameAndGrade() {
        employees.sort(
                Comparator.comparing(Employee::getDepartmentName)
                        .thenComparingInt(Employee::getGrade)
        );
    }
}