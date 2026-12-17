package Assisment;
import java.io.FileWriter;
import java.io.IOException;

class Welcome {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("C:\\Users\\yashv\\Downloads\\Java Codes\\src\\Assisment\\message.txt");

            fw.write("Welcome to File Handling");
            fw.close();

            // Append mode
            FileWriter fw2 = new FileWriter("C:\\Users\\yashv\\Downloads\\Java Codes\\src\\Assisment\\message.txt", true);

            fw2.append(" Stored in another folder");
            fw2.close();

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}