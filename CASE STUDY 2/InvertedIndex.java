import java.util.*;

class InvertedIndex {

    HashMap<String, ArrayList<Integer>> index;

    InvertedIndex() {
        index = new HashMap<>();
    }

    // Add term and posting list
    void addTerm(String term, ArrayList<Integer> postings) {
        index.put(term, postings);
    }

    // Display index
    void displayIndex() {

        System.out.println("Inverted Index:\n");

        for (String term : index.keySet()) {

            System.out.println(term + " -> " + index.get(term));
        }
    }

    // Intersection of two sorted lists
    ArrayList<Integer> intersect(ArrayList<Integer> list1,
                                 ArrayList<Integer> list2) {

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()) {

            if (list1.get(i).equals(list2.get(j))) {

                result.add(list1.get(i));
                i++;
                j++;
            }

            else if (list1.get(i) < list2.get(j)) {
                i++;
            }

            else {
                j++;
            }
        }

        return result;
    }

    // Multi-term AND query
    ArrayList<Integer> andQuery(String term1,
                                String term2,
                                String term3) {

        ArrayList<Integer> first =
                intersect(index.get(term1), index.get(term2));

        ArrayList<Integer> finalResult =
                intersect(first, index.get(term3));

        return finalResult;
    }
}