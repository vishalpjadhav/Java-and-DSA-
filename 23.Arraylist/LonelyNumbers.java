
import java.util.*;

public class LonelyNumbers {

    public static ArrayList<Integer> findLonely(ArrayList<Integer> list) {

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {

            int current = list.get(i);
            int count = 0;

            // Count frequency of current number
            for (int j = 0; j < list.size(); j++) {
                if (list.get(j) == current) {
                    count++;
                }
            }
            // Check frequency and neighbouring numbers
            if (count == 1 &&
                !list.contains(current - 1) &&
                !list.contains(current + 1)) {

                result.add(current);
            }
        }

        return result;
    }
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(6);
        list.add(5);
        list.add(8);

        System.out.println(findLonely(list));
    }
}
