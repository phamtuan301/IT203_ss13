import java.util.ArrayList;
import java.util.Iterator;

public class Ls1 {
    public static void main(String[] args) {
        ArrayList<Double> lists =  new ArrayList<Double>();
        lists.add(36.5);
        lists.add(40.2);
        lists.add(37.0);
        lists.add(12.5);
        lists.add(39.8);
        lists.add(99.9);
        lists.add(36.8);
        System.out.println(lists);

        Iterator<Double> iterator = lists.iterator();
        while (iterator.hasNext()) {
            Double temp = iterator.next();
            if (temp < 34.0 || temp>42.0) {
                iterator.remove();
            }
        }
        System.out.println(lists);
        double sum = 0;
        for (Double temp : lists) {
            sum += temp;
        }
        double average = sum/lists.size();
        System.out.println(average);
    }
}
