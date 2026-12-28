package tn.esprit.gestionemployees;

import java.util.Map;
import java.util.TreeMap;

public class CompanyMapManagement {

    public static void main(String[] args) {
        CompanyHashMap company = new CompanyHashMap();

        Employee sara = new Employee(
                3, "Ben Ali", "Sara", "IT", 2
        );

        Employee ahmed = new Employee(
                1, "Trabelsi", "Ahmed", "HR", 3
        );

        Employee lina = new Employee(
                2, "Mansour", "Lina", "Finance", 1
        );

        Department it = new Department(1, "IT");
        Department hr = new Department(2, "HR");
        Department finance = new Department(3, "Finance");

        company.addEmployeeDepartment(sara, it);
        company.addEmployeeDepartment(ahmed, hr);
        company.addEmployeeDepartment(lina, finance);

        System.out.println("--- Initial assignments ---");
        company.displayEmployeesAndDepartments();

        System.out.println("\n--- Assign Sara to HR instead of IT ---");
        company.addEmployeeDepartment(sara, hr);
        company.displayEmployeesAndDepartments();

        System.out.println("\n--- Employees ---");
        company.displayEmployees();

        System.out.println("\n--- Departments ---");
        company.displayDepartments();

        System.out.println("\n--- Searches ---");
        System.out.println("Sara found: " + company.searchEmployee(sara));
        System.out.println("HR found: " + company.searchDepartment(hr));
        System.out.println("IT found: " + company.searchDepartment(it));

        System.out.println("\n--- Sorted by employee id ---");

        TreeMap<Employee, Department> sorted = company.sortMap();

        for (Map.Entry<Employee, Department> entry : sorted.entrySet()) {
            System.out.println(
                    entry.getKey().getId() + " - "
                            + entry.getKey().getFirstName() + " -> "
                            + entry.getValue().getName()
            );
        }

        System.out.println("\n--- Remove Sara only if assigned to IT ---");
        company.removeEmployeeAndDepartment(sara, it);
        System.out.println(
                "Sara still present: " + company.searchEmployee(sara)
        );

        System.out.println("\n--- Remove Sara assigned to HR ---");
        company.removeEmployeeAndDepartment(sara, hr);
        System.out.println(
                "Sara still present: " + company.searchEmployee(sara)
        );

        System.out.println("\n--- Remove Ahmed ---");
        company.removeEmployee(ahmed);
        System.out.println(
                "Ahmed still present: " + company.searchEmployee(ahmed)
        );

        System.out.println("\n--- Remaining assignments ---");
        company.displayEmployeesAndDepartments();
    }
}