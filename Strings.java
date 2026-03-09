public class Strings {
    public static void main(String[] args) {
        String str="madm";
        String rev="";
        for(int i=str.length()-1;i>=0;i--)
        {
            rev=rev+str.charAt(i);
        }
        System.out.println(rev);
        if(str.equals(rev)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not");
        }
  
    }
}
