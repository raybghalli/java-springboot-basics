package org.cts.collections;

import org.cts.model.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class CollectionTodos {

    public static void main(String[] args) {

        //Map<String, Integer> productSales;
        //product with max sales

        Map<String, Integer> productSales = new HashMap<>();
        productSales.put("Laptop", 121);
        productSales.put("Mobile", 50);
        productSales.put("TV", 70);
        productSales.put("Monitor", 30);

        var productWithMaxSales = productSales.entrySet()
                .stream()
                .max((p1,p2)-> p1.getValue() - p2.getValue());

        System.out.println(productWithMaxSales);

        //List<String> line;
        //Hello sir, how are you? These are simple stream questions. Stream is an interface.
        //Find the frequency of each word

        String string = "Hello sir, how are you? These are simple stream questions. Stream is an interface.";
        //Clean String for better result
        String cleanString = string.replaceAll("[^a-zA-Z]", " ").toLowerCase();
        System.out.println(cleanString);
        String[] words = cleanString.split("\\s+");

        var wordCount2 = Arrays.stream(words).collect(Collectors.groupingBy(w->w , Collectors.counting()));
        System.out.println(wordCount2);

        Map<String,Integer> wordCount = new HashMap<>();

        for(String word: words){
            wordCount.put(word, wordCount.getOrDefault(word, 0)+1);
        }
        System.out.println(wordCount);


        //TreeSet<Employee>
        // order based on salary descending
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


        TreeSet<Employee> employeeTreeSet = new TreeSet<>(
                (e1,e2) -> Double.compare(e2.salary(), e1.salary())
        );

        employeeTreeSet.addAll(employees);
        System.out.println(employeeTreeSet);


        //Queue<Employee>
        // prioritized as per salary, (lowest first)

        PriorityQueue<Employee> employeePriorityQueue = new PriorityQueue<>(Comparator.comparing(Employee::salary));
        employeePriorityQueue.addAll(employees);
        System.out.println(employeePriorityQueue);

        //List<String> with duplicates
        // Remove duplicates and preserve the order
        List<String> stringList = List.of("Laptop", "Mobile", "Laptop", "Bike", "car", "bike");
        List<String> uniqueString = new ArrayList<>(new LinkedHashSet<>(stringList));
        System.out.println(uniqueString);

        //case insensitive
        var uniqueStringCaseInsensitive = stringList.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(uniqueStringCaseInsensitive);



    }
}
