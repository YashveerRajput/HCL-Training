package Assisment;
import java.io.File;
import java.io.IOException;

public class Student {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\yashv\\Downloads\\Java Codes\\src\\Assisment\\student.txt");
        try {
            if (file.exists()) {
                System.out.println("File already exists.");
            } else {
                if (file.createNewFile()) {
                    System.out.println("File created successfully.");
                } else {
                    System.out.println("File could not be created.");
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

}
