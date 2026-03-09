package CollectionsFramework;
import java.util.*;

public class Arraylist {
   public static void main(String[] args) {
    ArrayList<Integer>list=new ArrayList<>();
    list.add(10);
    list.add(20);
    list.add(10);
    list.addFirst(5);
    list.remove(1);
   
    System.out.println(list);
   } 
}
