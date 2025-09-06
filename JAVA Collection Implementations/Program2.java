/* 
 * Task:
Write a Java program that:

Accepts a sentence from the user using Scanner.
Example input:

css
Copy
Edit
I love java and I love coding in java
Split the sentence into words.

Store the words in:

a HashSet

a LinkedHashSet

a TreeSet

Print:

Total number of unique words

The contents of each set to observe the ordering differences
 * 
 */

import java.util.*;

public class Program2{

    public static void main(String[] args) {
        
       Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String value1 = scanner.nextLine();  // Read user input as a string 
       
        String[] words = value1.split("\\s+"); // Split the sentence into words

        for (String string : words) {
            System.out.println(string);  // Print each word
        }

        Set<String> hashSet = new HashSet<>(List.of(words));
        Set<String> linkedHashSet = new LinkedHashSet<>(List.of(words));
        Set<String> treeSet = new TreeSet<>(List.of(words));

        System.out.println("Total number of unique words: " + hashSet.size());

        System.out.println("HashSet contents: " + hashSet);
        System.out.println("LinkedHashSet contents: " + linkedHashSet);
        System.out.println("TreeSet contents: " + treeSet);

        scanner.close();

      
    }
}