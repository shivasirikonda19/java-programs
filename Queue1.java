import java.util.*;

public class Queue1 {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();

        q.add("A");
        q.add("B");
        q.add("C");
        q.poll();

        System.out.println(q);
    }
}
