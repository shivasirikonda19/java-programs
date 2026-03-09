public class First{
    public static void main(String[] args) {

        int n = 98765;   // direct value

         // handle negative numbers

        while (n >= 10) {
            n = n / 10;          // keep removing last digit
        }

        System.out.println("Starting (first) digit is: " + n);
    }
}
