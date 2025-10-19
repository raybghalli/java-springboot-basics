package org.cts.streams;

import org.cts.model.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeStreamTodos {


    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Amit Sharma", 75000.0, "Engineering", 29, "Male", "Bangalore"),
                new Employee(2, "Priya Verma", 82000.0, "Sales", 32, "Female", "Mumbai"),
                new Employee(3, "Ravi Kumar", 68000.0, "Sales", 27, "Male", "Delhi"),
                new Employee(4, "Sneha Reddy", 91000.0, "Finance", 35, "Female", "Hyderabad"),
                new Employee(5, "Arjun Mehta", 60000.0, "Engineering", 24, "Male", "Pune"),
                new Employee(6, "Neha Singh", 87000.0, "Engineering", 30, "Female", "Chennai"),
                new Employee(7, "Karan Patel", 72000.0, "HR", 28, "Male", "Ahmedabad"),
                new Employee(8, "Divya Joshi", 95000.0, "Finance", 33, "Female", "Bangalore"),
                new Employee(9, "Manish Tiwari", 64000.0, "Design", 26, "Male", "Kolkata"),
                new Employee(10, "Anjali Nair", 88000.0, "Design", 31, "Female", "Bangalore")
        );


        // Group employees based on dept
        System.out.println("Group employees based on dept");
        employees.stream().collect(Collectors.groupingBy(Employee::department))
                .forEach((d,e) -> {
                    System.out.println("Department: " + d);
                    System.out.println("Employees: " + e);
                    System.out.println();
                });

        // Count employees in each dept
        System.out.println();
        System.out.println("Count employees in each dept");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.counting()))
                .forEach((d,c) ->{
                    System.out.println("Department= " + d + " ------- Employee Count =" + c);
                });

        // All dept names

        System.out.println();
        System.out.println("All dept names");
        employees.stream()
                .map(Employee::department)
                .distinct()
                .forEach(System.out::println);


        // Average age for male and female
        System.out.println();
        System.out.println("Average age for male and female");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::gender, Collectors.averagingInt(Employee::age)))
                .forEach((g,a)-> System.out.println("For gender " + g + " average age is " + a));

        // Dept with max no. of employees
        System.out.println();
        System.out.println("Dept with max no. of employees");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.counting()))
                .entrySet()
                .stream()
                .max((e1,e2)-> e1.getValue().intValue() - e2.getValue().intValue())
                // OR .max(Map.Entry.comparingByValue())
                        .ifPresent(System.out::println);


        // Employees from Bengaluru, sorted by names
        System.out.println();
        System.out.println("Employees from Bengaluru, sorted by names");
        employees.stream()
                .filter(e -> e.location().equalsIgnoreCase("Bangalore"))
                .sorted(Comparator.comparing(Employee::name))
                .forEach(System.out::println);


        // Average salary for each dept 
        System.out.println();
        System.out.println("Average salary for each dept");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary)))
                .entrySet()
                .forEach(System.out::println);


    }

}
