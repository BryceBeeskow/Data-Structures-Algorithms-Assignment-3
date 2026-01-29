import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;


/*
 *Bryce Beeskow
 *CSC 420 Data Structures & Algorithms
 *Session 3 Alphabetical Order
 *2/2/2026
 */
public class AlphabeticalOrder {

    public static void main(String[] args) throws FileNotFoundException {
        //Displaying name and email as the first output
        System.out.println("Submitted by Bryce Beeskow - beeskowb@csp.edu");
        System.out.println("I certify that this is my work\n");
        
        // ArrayList was chosen because it maintains insertion order,
        // allows indexed access, and works efficiently with Radix sorting
        ArrayList<String> words = new ArrayList<>();
         
        // Load words from the input file.
        // All words are converted to lowercase to simplify alphabetical comparisons.
        Scanner scanner = new Scanner(new File("Words.txt"));
        while(scanner.hasNextLine()){
            words.add(scanner.nextLine().toLowerCase());
        }
        scanner.close();
         
        // Only the first 20 characters (index 0–19) are used for sorting.
        // Characters beyond index 19 are ignored as per assignment instructions.
        int maxIndex = 19;
         
        // Create 27 buckets for Radix sorting:
        // bucket 0 space or missing character
        // buckets 1–26 -> letters 'a' through 'z'
        // LinkedList is used for each bucket because it preserves insertion order,
        // which is required for a stable Radix sort.
        ArrayList<LinkedList<String>> buckets = new ArrayList<>();
            for(int i = 0; i < 27; i++){
            buckets.add(new LinkedList<>());
        }
         
        // Perform Radix Sort starting from the rightmost character (index 19)
        // and moving left to index 0.
        for(int index = maxIndex; index >= 0; index--){
            System.out.println("Iterating on index: " + index);
        
            // Place each word into the appropriate bucket based on the current character.
            // If the word is shorter than the current index or contains a space,
            // it is placed into bucket 0.
            for(String word : words){
                // Determine which bucket the current character belongs to
                int bucketIndex = 0;
                if(index < word.length()){
                    char letter = word.charAt(index);
                    if(letter >= 'a' && letter <= 'z'){
                        bucketIndex = (letter - 'a') + 1;
                    }
                }
                buckets.get(bucketIndex).add(word);
            }
            // Rebuild the word list by collecting items from each bucket
            // in order to maintain a stable sort.
            words.clear();
            
            for(LinkedList<String> bucket : buckets){
                while(!bucket.isEmpty()){
                    words.add(bucket.removeFirst());
                }
            }
            
            // Display the current ordering of words after this Radix iteration
            for(String word : words){
                System.out.println("    " + word);
            }
            System.out.println("");
        }
        //Sorting is complete
        System.out.println("Done...");
    }
}
