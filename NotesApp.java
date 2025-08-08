import java.io.*;
import java.util.Scanner;

public class NotesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        try {
            // ===== Writing to a file =====
            FileWriter writer = new FileWriter(fileName, true); // true → append mode
            System.out.println("Enter your note (type 'exit' to stop writing):");
            while (true) {
                String note = sc.nextLine();
                if (note.equalsIgnoreCase("exit")) break;
                writer.write(note + "\n");
            }
            writer.close();
            System.out.println("Notes saved successfully.\n");

            // ===== Reading from a file =====
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            System.out.println("----- Your Notes -----");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            fr.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
