import java.util.LinkedList;
public class LinkedList2
{
public static void main(String[] args)
{
LinkedList<String>food=new LinkedList<String>();
food.add("pizza");
food.add("burger");
food.add("hotdog");
food.remove(2);
food.addFirst("cake");


System.out.println(food);

}
}
