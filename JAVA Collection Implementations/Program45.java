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

public class Program45{

       public static void main(String[] args) {


           // Create a map
           Map<String, Integer> amap = new HashMap<>();

           // Add data
           amap.put("Apple", 10);
           amap.put("Banana", 20);
           amap.put("Orange", 15);

           // for-each loop over map entries
           for (Map.Entry<String, Integer> entry : amap.entrySet()) {
               System.out.println(entry.getKey() + " : " + entry.getValue());
           }

       }


    

}