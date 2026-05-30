import java.util.*;

public class Main {

    public static void main(String[] args) {

        InvertedIndex obj = new InvertedIndex();

        // Posting Lists
        obj.addTerm("machine",
                new ArrayList<>(Arrays.asList(
                        1, 4, 7, 12, 15, 20, 24, 30)));

        obj.addTerm("learning",
                new ArrayList<>(Arrays.asList(
                        2, 4, 8, 12, 18, 24, 30)));

        obj.addTerm("tutorial",
                new ArrayList<>(Arrays.asList(
                        4, 6, 9, 12, 17, 24, 30, 35)));

        // Display Index
        obj.displayIndex();

        System.out.println("\nQuery:");
        System.out.println("machine AND learning AND tutorial");

        // AND Query
        ArrayList<Integer> result =
                obj.andQuery("machine",
                             "learning",
                             "tutorial");

        System.out.println("\nDocuments containing all terms:");

        System.out.println(result);
    }
}