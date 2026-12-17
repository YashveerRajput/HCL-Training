package Assisment;
import java.io.File;
public class info {
    public static void main(String[] args) {
        File file = new File("String path = \"C:\\Users\\yashv\\Downloads\\Java Codes\\src\\Assisment\\info.txt");
        System.out.println("File Name: " + file.getName());
        System.out.println("Path: " + file.getPath());
        System.out.println("Absolute Path: " + file.getAbsolutePath());
    }

}
