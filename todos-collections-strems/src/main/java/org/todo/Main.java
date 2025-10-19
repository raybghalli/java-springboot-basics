package org.todo;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        //1. Store Tasks in a Collection
        List<StreamsToDO> todos = List.of(
                new StreamsToDO("T1", "Fix login bug", "Alice", LocalDate.of(2025, 9, 5), 1, false),
                new StreamsToDO("T2", "Update documentation", "Bob", LocalDate.of(2025, 9, 1), 3, true),
                new StreamsToDO("T3", "Code review", "Charlie", LocalDate.of(2025, 9, 3), 2, false),
                new StreamsToDO("T4", "Deploy to staging", "Alice", LocalDate.of(2025, 9, 3), 1, true),
                new StreamsToDO("T5", "Design new feature", "David", LocalDate.of(2025, 9, 15), 2, false),
                new StreamsToDO("T6", "Team meeting", "Eve", LocalDate.of(2025, 9, 3), 4, true),
                new StreamsToDO("T7", "Refactor code", "Bob", LocalDate.of(2025, 9, 12), 3, false),
                new StreamsToDO("T8", "Write unit tests", "Charlie", LocalDate.of(2025, 9, 8), 2, true),
                new StreamsToDO("T9", "Optimize queries", "David", LocalDate.of(2025, 9, 6), 1, false),
                new StreamsToDO("T9", "Optimize queries", "David", LocalDate.of(2025, 9, 6), 1, false),
                new StreamsToDO("T10", "Prepare demo", "Eve", LocalDate.of(2025, 8, 30), 5, true)
        );
        System.out.println("1. Store Tasks in a Collection".toUpperCase());
        System.out.println(todos);

        //2. Filter Pending Tasks
        var pendingTasks = todos.stream()
                .filter(t->!t.isCompleted())
                .toList();
        System.out.println("2. Filter Pending Tasks".toUpperCase());
        System.out.println(pendingTasks);

        //3. Sort Tasks by Priority and Due Date
        var sortedBasedOnPriorityAndDueDate = todos.stream()
                .sorted(Comparator.comparing(StreamsToDO::getPriority).thenComparing(StreamsToDO::getDueDate))
                .toList();
        System.out.println("3. Sort Tasks by Priority and Due Date".toUpperCase());
        System.out.println(sortedBasedOnPriorityAndDueDate);

        //4. Group Tasks by Status
        var groupByStatus = todos.stream()
                .collect(Collectors.groupingBy(StreamsToDO::isCompleted));
        System.out.println("4. Group Tasks by Status".toUpperCase());
        groupByStatus.forEach((key, value) -> System.out.println(key + "---" + value));

        //5. split tasks into completed vs incomplete.
        var splitByStatus = todos.stream()
                .collect(Collectors.partitioningBy(StreamsToDO::isCompleted));
        System.out.println("5. split tasks into completed vs incomplete.".toUpperCase());
        System.out.println(splitByStatus);

        //6. Find Overdue Tasks
        var overdueTodo = todos.stream()
                .filter(t-> (t.getDueDate().isBefore(LocalDate.now())))
                .toList();
        System.out.println("6. Find Overdue Tasks".toUpperCase());
        System.out.println(overdueTodo);

        //7. Remove Duplicates
        var uniqueTodos = todos.stream()
                .distinct()
                .toList();
        System.out.println("7. Remove Duplicates".toUpperCase());
        System.out.println(uniqueTodos);

        //8. Map Task Titles to Due Dates
        var mapOfTitleToDueDate = todos.stream()
                .collect(Collectors.groupingBy(StreamsToDO::getDueDate, Collectors.mapping(StreamsToDO::getTitle, Collectors.toList())));
        System.out.println("8. Map Task Titles to Due Dates".toUpperCase());
        mapOfTitleToDueDate.forEach((k,v)-> System.out.println(k + "--> " + v));

        //9. Count Tasks by Priority
        var countTasksByPriority = todos.stream()
                .collect(Collectors.groupingBy(StreamsToDO::getPriority, Collectors.counting()));
        System.out.println("9. Count Tasks by Priority".toUpperCase());
        countTasksByPriority.forEach((k,v)-> System.out.println(k + "--> " + v));

        //11. Generate Summary Report
        System.out.println();
        System.out.println("11.    Summary Report   ".toUpperCase());
        System.out.println("Total ToDO          = " + todos.size());
        System.out.println("Pending ToDO        = " + pendingTasks.size());
        System.out.println("Over Due ToDO       = " + overdueTodo.size());
        System.out.println();

        //10. Update Task Status in Bulk
        todos.stream()
                .filter(t->!t.isCompleted())
                .forEach(t->t.setCompleted(true));

        System.out.println("10. Update Task Status in Bulk".toUpperCase());
        System.out.println(todos);

    }

}