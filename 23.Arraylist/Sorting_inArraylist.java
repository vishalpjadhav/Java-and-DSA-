import java.util.*;
public class Sorting_inArraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.println("Unsorted :- "+list); // Ascending Order
        Collections.sort(list);
        System.out.println("Sorted :- "+list);
        Collections.sort(list, Collections.reverseOrder()); //Descending Order
        System.out.println("Reverse Order :- "+ list);
    }
}
