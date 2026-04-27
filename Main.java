import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // 1. Create an ArrayList
        ArrayList<Integer> marks = new ArrayList<>();

        // 2. Add 5 marks
        marks.add(85);
        marks.add(90);
        marks.add(75);
        marks.add(88);
        marks.add(92);
        System.out.println("Initial marks: " + marks);

        // 3. Insert a mark at a specific index
        marks.add(2, 80); // insert at index 2
        System.out.println("After insertion: " + marks);

        // 4. Update one mark
        marks.set(3, 95);
        System.out.println("After update: " + marks);

        // 5. Remove a mark using value
        marks.remove(Integer.valueOf(75));
        System.out.println("After removing 75: " + marks);

        // 6. Remove a mark using index
        marks.remove(1);
        System.out.println("After removing index 1: " + marks);

        // 7. Print the size of the list
        System.out.println("Size of list: " + marks.size());

        // 8. Check whether a mark exists
        System.out.println("Contains 90? " + marks.contains(90));

        // 9. Access and print element at index 2
        System.out.println("Element at index 2: " + marks.get(2));

        // 10a. Traverse using normal for loop
        System.out.println("Using normal for loop:");
        for (int i = 0; i < marks.size(); i++) {
            System.out.print(marks.get(i) + " ");
        }
        System.out.println();

        // 10b. Traverse using enhanced for loop
        System.out.println("Using enhanced for loop:");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();

        // 11. Clear the list
        marks.clear();
        System.out.println("After clearing: " + marks);
    }
}