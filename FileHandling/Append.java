package FileHandling;
import java.io.FileWriter;
import java.io.IOException;

public class Append {
    public static void main(String[] args) throws IOException {
        FileWriter writer=new FileWriter("data.txt",true);
        writer.write("\nHow are you");
        writer.close();
        System.out.println("data written Successfully");
    }
}

