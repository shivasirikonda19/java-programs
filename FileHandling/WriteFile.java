package FileHandling;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) throws IOException {
        FileWriter writer=new FileWriter("data.txt");
        writer.write("HELLO SHIVA SIRIKONDA");
        writer.close();
        System.out.println("data written Successfully");
    }
}
