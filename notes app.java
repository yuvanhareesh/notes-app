import java.io.*;
import java.util.Scanner;

public class NotesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        System.out.println("1. Write Note");
        System.out.println("2. Read Notes");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        try {
            if (choice == 1) {
                FileWriter fw = new FileWriter(fileName, true); // append mode
                System.out.print("Enter your note: ");
                String note = sc.nextLine();
                fw.write(note + "\n");
                fw.close();
                System.out.println("Note saved!");

            } else if (choice == 2) {
                BufferedReader br = new BufferedReader(new FileReader(fileName));
                String line;
                System.out.println("\n--- Your Notes ---");
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
                br.close();

            } else {
                System.out.println("Invalid choice");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
