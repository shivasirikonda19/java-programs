class Bank
{
    private int balance=5000;
    public int getBalance()
    {
        return balance;
    }
   
}
public class Encapsulation2
{
    public static void main(String[] args) {
        Bank b =new Bank();
     
        System.out.println(b.getBalance());
    }
}
