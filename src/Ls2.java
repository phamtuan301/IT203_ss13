import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ls2 {
    public static List<String> getList(List<String> list){
        List<String> result = new ArrayList<>();
        for (String s : list){
            if(!result.contains(s)){
                result.add(s);
            }
        }
        Collections.sort(result);
        return result;
    }
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("Paracetamol");
        list1.add("Ibuprofen");
        list1.add("Panadol");
        list1.add("Paracetamol");
        list1.add("Aspirin");
        list1.add("Ibuprofen");
        System.out.println(list1);
        List<String> result = getList(list1);
        System.out.println(result);
    }
}
