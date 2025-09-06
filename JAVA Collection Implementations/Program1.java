/*
 Write a program that:

Accepts a list of words (you can hardcode them or use Scanner to read from input).

Stores only unique words (no duplicates).

Prints how many unique words there are.

Prints all the unique words.

📌 Use either HashSet or TreeSet based on your understanding. */
import java.util.*;

public class Program1{
public static void main(String[] args) {
    
    Set<String> uniquewords = new LinkedHashSet();
    
        uniquewords.add("dog");
        uniquewords.add("cat");
        uniquewords.add("apple");
        uniquewords.add("zebra");
        uniquewords.add("banana");
        uniquewords.add("elephant");

    System.out.println(uniquewords.size());

    for ( String elementstring : uniquewords) {

        System.out.println(elementstring);        
    }

}

}