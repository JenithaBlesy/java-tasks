import java.io.*;
import java.util.Scanner;

public class FileHandlingUtility{

    public static void writeFile(String filename, String content) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(content);
            System.out.println("File written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("Reading file contents:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void modifyFile(String filename, String content) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write("\n" + content);
            System.out.println("File modified (appended) successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filename = "example.txt";

        System.out.println("Enter content to write to file:");
        String content = scanner.nextLine();

        writeFile(filename, content);   
        readFile(filename);             
        System.out.println("Enter content to append to file:");
        String appendContent = scanner.nextLine();
        modifyFile(filename, appendContent);  
        readFile(filename);             
    }
}
