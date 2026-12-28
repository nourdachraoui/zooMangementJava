package tn.esprit.gestionemployees;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CompanyHashMap {

    private final HashMap<Employee, Department> assignments = new HashMap<>();

    public void addEmployeeDepartment(Employee employee,
                                      Department department) {
        assignments.put(employee, department);
    }

    public void displayEmployeesAndDepartments() {
        for (Map.Entry<Employee, Department> entry : assignments.entrySet()) {
            System.out.println(
                    entry.getKey() + " -> " + entry.getValue()
            );
        }
    }

    public void removeEmployee(Employee employee) {
        assignments.remove(employee);
    }

    public void removeEmployeeAndDepartment(Employee employee,
                                            Department department) {
        assignments.remove(employee, department);
    }

    public void displayEmployees() {
        for (Employee employee : assignments.keySet()) {
            System.out.println(employee);
        }
    }

    public void displayDepartments() {
        for (Department department : assignments.values()) {
            System.out.println(department);
        }
    }

    public boolean searchEmployee(Employee employee) {
        return assignments.containsKey(employee);
    }

    public boolean searchDepartment(Department department) {
        return assignments.containsValue(department);
    }

    public TreeMap<Employee, Department> sortMap() {
        return new TreeMap<>(assignments);
    }
}