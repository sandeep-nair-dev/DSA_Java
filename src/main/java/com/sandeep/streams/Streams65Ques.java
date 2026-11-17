package com.sandeep.streams;

import java.util.*;

public class Streams65Ques {
    //From AshishPanda Medium resource
    //https://medium.com/@asishpanda444/stream-api-coding-qna-8df8682b7e2a
    public static void main(String[] args) {
        // Q1, Q2, Q3, Q7, Q9 - Integer operations
        ArrayList<Integer> numbers = new ArrayList<>(
                List.of(12, 7, 4, 9, 16, 3, 8, 4, 7)
        );

        //Q1. Filter Even Numbers from a List
        List<Integer> a1 = numbers.stream().filter(t -> t % 2 == 0).toList();
        System.out.println(a1);

        //Q2. Find Maximum in a List
        Integer a2 = numbers.stream().max(Integer::compare).orElseThrow();
        System.out.println(a2);

        //Q3. Sort a List
        List<Integer> a3 = numbers.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(a3);

        // Q4, Q6, Q8, Q10 - String operations
        ArrayList<String> words = new ArrayList<>(
                List.of("Aarav", "Riya", "Ananya", "Kabir", "Amit",
                        "Java", "SQL", "Spring", "API", "Docker",
                        "java", "stream", "api", "lambda")
        );
        //Q4. Count Strings with Specific Prefix
        long a4 = words.stream().filter(t -> t.startsWith("A")).count();
        System.out.println(a4);

        //Q5. Find First Non-Repeated Character in a String
        //Find the first non-repeated character in a string.
        //If first index of character is equal to index of character when found from last of the string, it means it doesnt repeat.
        String input = "swiss";
        Optional<Character> a5 = input.chars().mapToObj(c -> (char) c).filter(t -> input.indexOf(t) == input.lastIndexOf(t))
                .findFirst();
        System.out.println(a5);

        //Q6. Convert List of Strings to Uppercase
        //Question: Convert all strings in a list to uppercase.

        List<String> a6 = words.stream().map(String::toUpperCase).toList();
        System.out.println(a6);

        //Q7. Sum of Numbers in a List
        //Question: Calculate the sum of all numbers in a list.
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        //Q8. Check if Any String Matches a Condition
        //Question: Check if any string in a list contains “API”.
        boolean b = words.stream().anyMatch(t -> t.contains("API"));
        System.out.println(b);

    }
}
