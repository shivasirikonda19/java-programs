class Bank
{
    private int balance=5000;
    public int getBalance()
    {
        return balance;
    }
    public void setBalance(int b)
    {
        balance=b;
    }
}
public class Encapsulation3
{
    public static void main(String[] args) {
        Bank b= new Bank();
        b.setBalance(3000);
        System.out.println(b.getBalance());
    }
}

