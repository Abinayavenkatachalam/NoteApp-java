import java.io.*;
import java.util.*;

public class NoteApp {

    static ArrayList<String> notes = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addNote() {
        System.out.println("Enter your note:");
        String note = sc.nextLine();
        notes.add(note);
        System.out.println("Note added successfully!");
    }

    public static void viewNotes() {
        if(notes.isEmpty()) {
            System.out.println("No notes available.");
            return;
        }

        System.out.println("Your Notes:");
        for(int i = 0; i < notes.size(); i++) {
            System.out.println((i+1) + ". " + notes.get(i));
        }
    }

    public static void deleteNote() {
        viewNotes();
        System.out.println("Enter note number to delete:");
        int num = sc.nextInt();
        sc.nextLine();

        if(num > 0 && num <= notes.size()) {
            notes.remove(num-1);
            System.out.println("Note deleted.");
        } else {
            System.out.println("Invalid number.");
        }
    }

    public static void saveNotes() throws IOException {
        FileWriter fw = new FileWriter("notes.txt");
        for(String note : notes) {
            fw.write(note + "\n");
        }
        fw.close();
        System.out.println("Notes saved to file.");
    }

    public static void loadNotes() throws IOException {
        File file = new File("notes.txt");
        if(!file.exists()) return;

        Scanner fileReader = new Scanner(file);
        while(fileReader.hasNextLine()) {
            notes.add(fileReader.nextLine());
        }
        fileReader.close();
    }

    public static void main(String[] args) throws IOException {

        loadNotes();

        while(true) {
            System.out.println("\n1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Delete Note");
            System.out.println("4. Save Notes");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1: addNote(); break;
                case 2: viewNotes(); break;
                case 3: deleteNote(); break;
                case 4: saveNotes(); break;
                case 5:
                    saveNotes();
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}