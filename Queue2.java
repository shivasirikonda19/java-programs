import java.util.*;

public class Queue2 {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();

        q.add("A");
        q.add("B");
        q.add("C");

        System.out.println("Removed: " + q.poll());
        System.out.println(q);
    }
}
