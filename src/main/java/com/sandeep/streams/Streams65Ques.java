package com.sandeep.streams;

import java.util.*;
import java.util.stream.Collectors;

public class Streams65Ques {
    //From AshishPanda Medium resource
    //https://medium.com/@asishpanda444/stream-api-coding-qna-8df8682b7e2a
    public static void main(String[] args) {
        // Q1, Q2, Q3, Q7, Q9 - Integer operations
        ArrayList<Integer> numbers = new ArrayList<>(List.of(12, 7, 4, 9, 16, 3, 8, 4, 7));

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
        ArrayList<String> words = new ArrayList<>(List.of("Aarav", "Riya", "Ananya", "Kabir", "Amit", "Java", "SQL", "Spring", "API", "Docker", "java", "stream", "api", "lambda"));
        //Q4. Count Strings with Specific Prefix
        long a4 = words.stream().filter(t -> t.startsWith("A")).count();
        System.out.println(a4);

        //Q5. Find First Non-Repeated Character in a String
        //Find the first non-repeated character in a string.
        //If first index of character is equal to index of character when found from last of the string, it means it doesnt repeat.
        String input = "swiss";
        Optional<Character> a5 = input.chars().mapToObj(c -> (char) c).filter(t -> input.indexOf(t) == input.lastIndexOf(t)).findFirst();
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

        // Q9. Find Duplicate Elements in a List
        List<Integer> q9 = Arrays.asList(1, 2, 3, 4, 2, 5, 1);
        HashSet<Integer> hashset = new HashSet<>();
        Optional<Integer> a9 = q9.stream().filter(t -> !hashset.add(t)).findAny();
        System.out.println(a9.get());

        // Q10. Group Strings by Length
        List<String> q10 = Arrays.asList("Java", "Stream", "API", "Code", "Fun");
        Map<Integer, List<String>> a10 = q10.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(a10);
        // Q11. Flatten a List of Lists
        List<List<Integer>> q11 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5), Arrays.asList(6, 7, 8, 9));
        List<Integer> a11 = q11.stream().flatMap(Collection::stream).toList();
        System.out.println(a11);
        // Q12. Concatenate Strings in a List
        List<String> q12 = Arrays.asList("Stream", "API", "is", "powerful");
        String a12 = q12.stream().reduce("", (s1,s2)-> s1+" "+s2).trim();
        System.out.println(a12);


// Q13. Find the Longest String in a List
        List<String> q13 = Arrays.asList("Java", "Stream", "API", "Development");




// Q14. Count Frequency of Each Character in a String
        String q14 = "success";




// Q15. Calculate Sum Using Parallel Stream
        List<Integer> q15 = Arrays.asList(1, 2, 3, 4, 5);




// Q16. Join Strings Using a Custom Delimiter
        List<String> q16 = Arrays.asList("Java", "Stream", "API");




// Q17. Remove Null Values from a List
        List<String> q17 = Arrays.asList("Java", null, "Stream", null, "API");




// Q18. Calculate Average of Numbers
        List<Integer> q18 = Arrays.asList(10, 20, 30, 40, 50);




// Q19. Convert a List into a Map (String -> Length)
        List<String> q19 = Arrays.asList("Java", "Stream", "API");




// Q20. Partition Numbers into Even and Odd
        List<Integer> q20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);




// Q21. Find the 3rd Largest Element in a List
        List<Integer> q21 = Arrays.asList(10, 20, 50, 40, 30);




// Q22. Find All Palindromic Strings
        List<String> q22 = Arrays.asList("radar", "level", "world", "java");




// Q23. Reverse Each String in a List
        List<String> q23 = Arrays.asList("Java", "Stream", "API");




// Q24. Filter a Map and Collect Keys into a List
        Map<String, Integer> q24 = Map.of("A", 5, "B", 15, "C", 10, "D", 20);




// Q25. Remove Duplicates from a List
        List<Integer> q25 = Arrays.asList(1, 2, 3, 2, 4, 3, 5);




// Q26. Find the Most Frequent Character in a String
        String q26 = "success";




// Q27. Find Common Elements Between Two Lists
        List<Integer> q27a = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> q27b = Arrays.asList(3, 4, 5, 6, 7);




// Q28. Find Sum of Squares of Even Numbers
        List<Integer> q28 = Arrays.asList(1, 2, 3, 4, 5, 6);




// Q29. Partition Strings into Palindromes and Non-Palindromes
        List<String> q29 = Arrays.asList("radar", "level", "java", "stream");




// Q30. Skip First 3 Elements and Get Next 2
        List<Integer> q30 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);



//        Intermediate Stream Operations

// Q31. Find the Longest Word in a Sentence
        String q31 = "Java Stream API is very powerful";




// Q32. Compute Cartesian Product of Two Lists
        List<Integer> q32a = Arrays.asList(1, 2, 3);
        List<Integer> q32b = Arrays.asList(4, 5);




// Q33. Find Top 3 Highest Scoring Students
        record Student(String name, int score) {
        }

        List<Student> q33 = Arrays.asList(new Student("Alice", 85), new Student("Bob", 92), new Student("Charlie", 88), new Student("Dave", 78), new Student("Eve", 91));




// Q34. Group Strings by Their First Character
        List<String> q34 = Arrays.asList("apple", "banana", "avocado", "blueberry", "cherry");




// Q35. Concatenate Strings in Reverse Order Using Reduce
        List<String> q35 = Arrays.asList("Stream", "API", "is", "awesome");




// Q36. Find Median of a List
        List<Integer> q36 = Arrays.asList(3, 1, 4, 2, 5);




// Q37. Group Employees by Department and Then by Age
        record Employee(String name, String department, int age, double salary) {
        }

        List<Employee> q37 = Arrays.asList(new Employee("Alice", "HR", 25, 50000), new Employee("Bob", "IT", 30, 80000), new Employee("Charlie", "HR", 30, 60000), new Employee("Dave", "IT", 25, 70000));




// Q38. Detect Cycles in a Graph-Like Structure
        record Node(int id, int parentId) {
        }

        List<Node> q38 = Arrays.asList(new Node(1, 0), new Node(2, 1), new Node(3, 2), new Node(4, 3), new Node(5, 4), new Node(2, 5));




// Q39. Find the Word with Maximum Vowels
        List<String> q39 = Arrays.asList("stream", "java", "programming", "awesome");




// Q40. Compute Running Sum of a List
        List<Integer> q40 = Arrays.asList(1, 2, 3, 4, 5);




// Q41. Generate First N Fibonacci Numbers Using Streams
        int q41 = 10;




// Q42. Find Highest-Paid Employee in Each Department
        List<Employee> q42 = Arrays.asList(new Employee("Alice", "HR", 25, 50000), new Employee("Bob", "IT", 30, 80000), new Employee("Charlie", "IT", 28, 75000), new Employee("Dave", "HR", 32, 60000), new Employee("Eve", "Finance", 27, 70000));




// Q43. Group Words by Length and Sort Each Group
        List<String> q43 = Arrays.asList("java", "stream", "api", "example", "code", "test");




// Q44. Calculate Product of All Numbers Using Reduce
        List<Integer> q44 = Arrays.asList(1, 2, 3, 4, 5);




// Q45. Create Sliding Windows of Size 3
        List<Integer> q45 = Arrays.asList(1, 2, 3, 4, 5, 6);




// Q46. Group Anagrams Together
        List<String> q46 = Arrays.asList("listen", "silent", "enlist", "google", "elbow", "below");




// Q47. Generate a Number Pyramid Using Streams
        int q47 = 5;




// Q48. Find Maximum Path Sum in a Triangle
        List<List<Integer>> q48 = Arrays.asList(Arrays.asList(3), Arrays.asList(7, 4), Arrays.asList(2, 4, 6), Arrays.asList(8, 5, 9, 3));




// Q49. Find All Non-Repeating Characters in a String
        String q49 = "swiss";




// Q50. Generate All Subsequences of a String
        String q50 = "abc";




// Q51. Count Frequency of Each Character in a String
        String q51 = "success";




// Q52. Flatten a Nested List
        List<List<Integer>> q52 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5), Arrays.asList(6, 7, 8, 9));



//        Advanced Stream Operations

// Q53. Find All Duplicate Elements in a List
        List<Integer> q53 = Arrays.asList(1, 2, 3, 4, 2, 5, 3, 6);




// Q54. Convert Map to List of Key-Value Strings
        Map<String, Integer> q54 = Map.of("A", 1, "B", 2, "C", 3);




// Q55. Check if a List is Sorted in Ascending Order
        List<Integer> q55 = Arrays.asList(1, 2, 3, 4, 5);




// Q56. Generate All Contiguous Subarrays of a List
        List<Integer> q56 = Arrays.asList(1, 2, 3);




// Q57. Combine Two Lists into a Map
        List<String> q57a = Arrays.asList("A", "B", "C");
        List<Integer> q57b = Arrays.asList(1, 2, 3);




// Q58. Find All Pairs with a Given Sum
        List<Integer> q58 = Arrays.asList(1, 2, 3, 4, 5);
        int q58Target = 6;




// Q59. Generate 5 Random Numbers Between 1 and 99
        int q59 = 5;




// Q60. Find Longest Increasing Subsequence
        List<Integer> q60 = Arrays.asList(10, 9, 2, 5, 3, 7, 101, 18);




// Q61. Sort Elements Based on Frequency (Descending)
        List<Integer> q61 = Arrays.asList(4, 5, 6, 5, 4, 3);




// Q62. Convert Strings to Sentence Case
        List<String> q62 = Arrays.asList("java", "stream", "api");



    }
}
