// Task:

// Accept a sentence from the user.

// Count the frequency of each word (like you did before).

// Find the word(s) that appear the most times.

// Print:

// The word(s) with highest frequency.

// The count of that word.

// Example

// Input:

// I love java and I love coding in java java


// Output:

// Most Frequent Word(s): java  
// Frequency: 3

import java.util.*;
import java.util.Scanner;

public class Program45{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String sentence = sc.nextLine();
        String[] words= sentence.split("\\s+");
        Map<String, Integer> wordcounter = new LinkedHashMap<>();
        for (String word: words){
            word = word.toLowerCase();
            wordcounter.put( word, wordcounter.getOrDefault(word, 0) + 1);
        }

    int maxFrequency = 0;
    List<String

    }

}