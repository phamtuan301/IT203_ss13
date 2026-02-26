
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Ls3 {
    public static <T> List<T> findCommandPatients (List<T> list1, List<T> list2) {
        List<T> result = new ArrayList<T>();
        for (T item : list1) {
            if (list2.contains(item) && !result.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        List<Integer> prikey = new ArrayList<>();
        prikey.add(101);
        prikey.add(102);
        prikey.add(105);

        List<Integer> forkey = new ArrayList<>();
        forkey.add(102);
        forkey.add(105);
        forkey.add(108);

        List<Integer> result1 = findCommandPatients(prikey, forkey);
        System.out.println(result1);


        List<String> list1 = new ArrayList<>();
        list1.add("DN01");
        list1.add("DN02");
        list1.add("DN03");

        List<String> list2 = new ArrayList<>();
        list2.add("DN04");
        list2.add("DN02");

        List<String>  result2 = findCommandPatients(list1, list2);
        System.out.println(result2);
    }
}
