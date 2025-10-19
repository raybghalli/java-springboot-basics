package org.cts.streams;

import org.cts.model.Task;

import java.util.*;
import java.util.stream.Collectors;

/*Stream Api Todos:
    1.Create a list of tasks
    2.Find the task with max priority
    3.Get a List containing only titles
    4.Find all the tasks with priority > 3
    5.Sort tasks based on priority descending and title ascending
    6.Update all the tasks from Pending to Completed.*/

public class StreamsToDo {

    public static void main(String[] args) {

        findTaskWithMaxPriority();
        getTitles();
        filterTaskBasedOnGivenPriority();
        sortBasedOnPriorityAndTitle();
        changeStatusFromPendingToCompleted();

        filteringAllTheTaskKaranIsDoing();

        groupByUser();

    }

    public static List<Task> createTasks(){

        List<Task> taskList = new ArrayList<>();
        taskList.add(new Task(1, "Git", 2 , "Done", List.of("Harsh", "Karan")));
        taskList.add(new Task(2, "Lambda", 1 , "Done", List.of("Harsh")));
        taskList.add(new Task(3, "Streams", 3 , "In-progress", List.of("Javed")));
        taskList.add(new Task(4, "Docker", 5 , "Pending", List.of("Suraj", "Karan")));
        taskList.add(new Task(5, "Kubernetes", 4 , "Pending", List.of("Amit")));

        return taskList;
    }

    public static void findTaskWithMaxPriority(){

        List<Task> taskList = createTasks();
        System.out.println("1. findTaskWithMaxPriority");
        Optional<Task> max = taskList.stream()
                .max(Comparator.comparingInt(Task::getPriority));

        max.ifPresent(System.out::println);

    }

    public static void getTitles() {

        List<Task> taskList = createTasks();
        System.out.println("2. Get Titles");
        taskList.stream()
                .map(Task::getTitle)
                .forEach(System.out::println);
    }

    public static void filterTaskBasedOnGivenPriority() {

        List<Task> taskList = createTasks();
        System.out.println("3. filterTaskBasedOnGivenPriority");

        taskList.stream()
                .filter(t -> t.getPriority() > 3)
                .forEach(System.out::println);
    }

    public static void sortBasedOnPriorityAndTitle() {

        List<Task> taskList = createTasks();
        System.out.println("4. sortBasedOnPriorityAndTitle");

        taskList.stream()
                .sorted(Comparator.comparing(Task::getPriority).thenComparing(Task::getTitle))
                .forEach(System.out::println);
    }

    public static void changeStatusFromPendingToCompleted() {

        List<Task> taskList = createTasks();
        System.out.println("5. changeStatusFromPendingToCompleted");

        taskList.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("Pending"))
                .forEach(t->t.setStatus("Completed"));
        taskList.forEach(System.out::println);

    }

    public static void filteringAllTheTaskKaranIsDoing() {

        List<Task> taskList = createTasks();
        System.out.println();
        System.out.println("filteringAllTheTaskKaranIsDoing");

        taskList.stream()
                .filter(t -> t.getUsers().contains("Karan"))
                .map(Task::getTitle)
                .forEach(System.out::println);
    }

    public static void groupByUser() {

        List<Task> taskList = createTasks();
        System.out.println();
        System.out.println("groupByUser");

        Map<String, List<Task>> taskByUser = taskList.stream()
                .flatMap(t -> t.getUsers().stream().map(user -> Map.entry(user, t)))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey, Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));

        taskByUser.forEach(
                (user, tasks) -> {
                    System.out.println();
                    System.out.println();
                    System.out.println("User : " + user);
                    tasks.forEach(t -> {System.out.printf("Task :" + t);
                                            System.out.println();});
                }
        );

    }

}
