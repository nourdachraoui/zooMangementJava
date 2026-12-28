package tn.esprit.gestionemployees;

public class EmployeeManagement {

    public static void main(String[] args) {
        CompanyArrayList company = new CompanyArrayList();

        Employee employee1 = new Employee(
                3, "Ben Ali", "Sara", "IT", 2
        );

        Employee employee2 = new Employee(
                1, "Trabelsi", "Ahmed", "HR", 3
        );

        Employee employee3 = new Employee(
                4, "Mansour", "Lina", "IT", 1
        );

        Employee employee4 = new Employee(
                2, "Ayari", "Youssef", "Finance", 2
        );

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addEmployee(employee3);
        company.addEmployee(employee4);

        System.out.println("--- All employees ---");
        company.displayEmployee();

        System.out.println("\n--- Search by last name ---");
        System.out.println(
                "Trabelsi found: " + company.searchEmployee("Trabelsi")
        );
        System.out.println(
                "Unknown found: " + company.searchEmployee("Unknown")
        );

        // Same id and last name: equals() considers them equal.
        Employee sameEmployee = new Employee(
                3, "Ben Ali", "Different", "Marketing", 5
        );

        System.out.println("\n--- Search by employee ---");
        System.out.println(
                "Equivalent employee found: "
                        + company.searchEmployee(sameEmployee)
        );

        System.out.println("\n--- Sorted by id ---");
        company.sortEmployeeById();
        company.displayEmployee();

        System.out.println("\n--- Sorted by department and grade ---");
        company.sortEmployeeByDepartementNameAndGrade();
        company.displayEmployee();

        System.out.println("\n--- Delete employee with id 3 ---");
        company.deleteEmployee(sameEmployee);
        company.displayEmployee();

        System.out.println(
                "Deleted employee still present: "
                        + company.searchEmployee(employee1)
        );
    }
}