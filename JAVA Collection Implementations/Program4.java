//  Java Collections Challenge: Word Frequency Counter
// Task:

// Accept a sentence from the user.

// Split it into words.

// Count how many times each word appears.

// Print each word along with its count.

// Maintain the order in which words first appeared in the sentence.

// Requirements:

// Use a Map to store the word counts.

// Use the right Map implementation to preserve the order (hint: think about insertion order).

// You may use any other collections (like List or Set) if helpful.

import java.util.*;

public class Program4{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String sentence = scanner.nextLine();
        String[] words = sentence.split("\\s+");

        Map<String, Integer> wordcounter = new LinkedHashMap<>();

      for (String word : words) {
        word = word.toLowerCase();
        if(!wordcounter.containsKey(word))
            wordcounter.put(word,1);
            else
            wordcounter.put(word, wordcounter.getOrDefault(word, 0) + 1);
        }

    System.out.println("Word Count: " + wordcounter);
    
       
       
        
    }

}