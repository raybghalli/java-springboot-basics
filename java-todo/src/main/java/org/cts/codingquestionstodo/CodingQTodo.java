package org.cts.codingquestionstodo;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CodingQTodo {

    public static void main(String[] args) {

//    How to reverse string in java?
        String s = "Reverse";
        StringBuilder sb = new StringBuilder(s);
        System.out.println("1 -------------------");
        System.out.println(sb.reverse().toString());

//    Write a Java 8 program to remove the duplicate elements from the list?
        List<String> stringList = List.of("Java", "Python", "React", "Java");
        var uniqueList = stringList.stream()
                .distinct()
                .toList();

        System.out.println();
        System.out.println("2-----------------");
        System.out.println(uniqueList);

//    Program to print non-repeating character from integer array
        int[] intArr = {1,2,5,3,4,2,1,7};

        Map<Integer, Integer> map = new HashMap<>();
        for(int n : intArr){
            map.put(n, map.getOrDefault(n, 0)+1);
        }
        System.out.println();
        System.out.println("3------------------");
        map.entrySet().stream()
                .filter(e->e.getValue()==1)
                .forEach(System.out::println);


//    Given list of integers, sort all values in descending order using stream
        List<Integer> integerList = List.of(1,4,6,7,2,3,8,5);

        System.out.println();
        System.out.println("4------------------");
        integerList.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);


//    Program to count occurrence of words in a string using java 8
        System.out.println();
        System.out.println("5------------------");

        String string = "Hello sir, how are you? These are simple stream questions. Stream is an interface.";
        //Clean String for better result
        String cleanString = string.replaceAll("[^a-zA-Z]", " ").toLowerCase();
        System.out.println(cleanString);
        String[] words = cleanString.split("\\s+");

        var wordCount2 = Arrays.stream(words).collect(Collectors.groupingBy(w->w , Collectors.counting()));
        System.out.println(wordCount2);

//    Program to count occurrence of each character in a string
        System.out.println();
        System.out.println("6------------------");

        String s1 = "occurrence";
        Map<Character, Integer> map1 = new HashMap<>();
        for(char c : s1.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0)+1);
        }
        System.out.println(map1);

//    Java program - Remove duplicate values(They will share one link) Input - 1,2,3,4,1,2,3,4,5 Output – 5
        System.out.println();
        System.out.println("7------------------");

        List<Integer> integerList1 = List.of(1,2,3,4,1,2,3,4,5);
        integerList1.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e->e.getValue() ==1)
                .forEach(System.out::println);


//    Roman to Integer

//    Array contains multiple duplicate elements and a single unique element. Find and return that unique element
         /// Solution is similar to 7

//    Find unique number from the list(Input is int array)
         //// Solution is similar to 7

//    There is a list of number from 1 to 20 and there are three threads which will print the numbers Thread-1 will print numbers which are divisible by 3 Thread-2 will print numbers which are divisible by 5 Thread-3 will print remaining numbers in the list How will you approach this and what if numbers to be printed sequentially as well from 1 to 20.

//    There is an array of numbers and given a variable K (let say has value 4) Need to find pair of numbers in the list such that when you divide them the remainder is equal to K Or Need to find pair of numbers in the list such the when you sum then you will get the sum as K.
        System.out.println();
        System.out.println("12------------------");
        int k=4;
        int[] arr = {1,2,4,8,5,29,1,3,7,2,2};

        for(int i=0; i<arr.length-1; i++){
            if((arr[i+1] % arr[i]) == 4 || (arr[i] + arr[i+1] == 4)){
                System.out.println("Pair = " + arr[i] +", " + arr[i+1]);
            }
        }


//    Need to complete the code for the below ‘check’ function: public boolean check(String target, String[] arr) {               // To-Do    } check("abcdef", ["ab", "cd", "abc", "de", "def", "ef"]);  // true check("xabcdef", ["ab", "cd", "abc", "de", "def", "ef"]); // false given array of String and a target string need to find out if the strings in the given array concatenates and form the target string. If form then return true else false.
//    Remove duplicate characters in the given string. Below are the constraints needs to be followed: a. Can’t use any Collection like Set, Map for duplicate character checking b. Time complexity should be O(n) c. No use of String comparison method d. Not take each char and compare it with string or other character e. Return value should be string without duplicate characters.

    }

}
