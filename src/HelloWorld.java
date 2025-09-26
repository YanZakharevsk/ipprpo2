import java.io.IOException;
import java.io.OutputStreamWriter;


public class HelloWorld{
    public static void main(String[] args) {
        String text = "Привет, мир!, Hello Vitaly!";
        try (OutputStreamWriter writer = new OutputStreamWriter(System.out)) {
            writer.write(text);
            writer.flush(); // Убедимся, что всё записано
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}