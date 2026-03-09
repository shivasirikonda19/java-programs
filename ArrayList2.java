import java.util.*;

public class ArrayList2{
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();

        list.add("Java");
        list.add("Python");
        list.add("Java"); // duplicate allowed
        list.set(1, "oracle");
        list.remove(1);
        
        System.out.println(list);
    }
}
