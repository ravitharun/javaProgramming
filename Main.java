import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        TreeMap<Integer,String> names = new TreeMap<>();

        names.put(1,"Ravi");
        names.put(3,"Ravi");  // duplicate
        names.put(2,"John");

        System.out.println(names.remove(1));
        System.out.println(names.get(2));
        
        System.out.println(names);


    }
}