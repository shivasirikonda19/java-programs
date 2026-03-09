public class Palindrome {
    public static void main(String[] args) {
      int num=12321;
      int rev=0;
      while(num>0)
      {
        int x=num%10;
        rev=rev*10+x;
        num=num/10;

      }
      if(num==rev)
      System.out.println(num%10);
      System.out.println(rev);
      System.out.println("palindrome");

}
}
