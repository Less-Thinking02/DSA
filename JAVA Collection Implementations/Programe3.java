/*Write a Java program that:

Accepts a sentence from the user using Scanner.

Splits it into words.

Stores the words in:

An ArrayList

A LinkedList

An ArrayDeque

Then do the following:

Print the original order of words from each collection.

Reverse the order of elements in each collection and print.

Add a new word ("JavaRocks") to each collection at the start and end.

Remove the first and last element from each collection.

Print the final state of all collections.

 */
import java.util.*;

public class Programe3 {
    public static void main(String[] args) {

        
            Scanner scanner = new Scanner(System.in);
System.out.println("Enter a sentence: ");
    String sentence = scanner.nextLine();
    String[] words = sentence.split("\\s+");


  

List<String> arraylist = new ArrayList<>(List.of(words));
List<String> linkedList = new LinkedList<>(List.of(words));
Deque<String> arrayDeque = new ArrayDeque<>(List.of(words));

    System.out.println("Original ArrayList: " + arraylist);
    System.out.println("Original LinkedList: " + linkedList);       
    System.out.println("Original ArrayDeque: " + arrayDeque);
    Collections.reverse(arraylist);
    Collections.reverse(linkedList);
    // Reverse ArrayDeque by converting to a List, reversing, and updating the deque
    // List<String> dequeList = new ArrayList<>(arrayDeque);
    // Collections.reverse(dequeList);
    // arrayDeque.clear();
    // for (String word : dequeList) {
    //     arrayDeque.add(word);
    // }

    List <String> dequeList = new ArrayList<>(arrayDeque);
    Collections.reverse(dequeList);
    arrayDeque.clear();
    for ( String element: dequeList) {
       arrayDeque.add(element);
    }
     
    System.out.println("Reversed ArrayList: " + arraylist);
    System.out.println("Reversed LinkedList: " + linkedList);
    System.out.println("Reversed ArrayDeque: " + arrayDeque);

    arraylist.add(0, "JavaRocks");
    arraylist.add("JavaRocks");

    linkedList.add(0, "JavaRocks");
    linkedList.add("JavaRocks");

    arrayDeque.addFirst("JavaRocks");
    arrayDeque.addLast("JavaRocks");



    arraylist.remove(0);
    arraylist.remove(arraylist.size() - 1);

    linkedList.remove(0);
    linkedList.remove(linkedList.size() - 1);

    arrayDeque.removeFirst();
    arrayDeque.removeLast();

    System.out.println("Final ArrayList: " + arraylist);
System.out.println("Final LinkedList: " + linkedList);
System.out.println("Final ArrayDeque: " + arrayDeque);

    }


}
