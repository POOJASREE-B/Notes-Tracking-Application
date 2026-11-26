import model.Note;
import repository.NoteRepository;
import service.NoteService;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static NoteService service = new NoteService(new NoteRepository());

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("===== NOTES APPLICATION =====");
            System.out.println("1. Create note");
            System.out.println("2. View a note");
            System.out.println("3. Update a note");
            System.out.println("4. Delete a note");
            System.out.println("5. View all notes");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                createNote();
            } else if (choice.equals("2")) {
                viewNote();
            } else if (choice.equals("3")) {
                updateNote();
            } else if (choice.equals("4")) {
                deleteNote();
            } else if (choice.equals("5")) {
                viewAllNotes();
            } else if (choice.equals("0")) {
                running = false;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void createNote() {
        String title = "";
        while (title.isEmpty()) {
            System.out.print("Enter title: ");
            title = scanner.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
            }
        }

        System.out.println("Enter content (press Enter on an empty line to finish):");
        String content = "";
        String line = scanner.nextLine();
        while (!line.isEmpty()) {
            if (content.isEmpty()) {
                content = line;
            } else {
                content = content + "\n" + line;
            }
            line = scanner.nextLine();
        }

        Note note = service.createNote(title, content);
        System.out.println("Note created successfully!");
        printNote(note);
    }

    private static void viewNote() {
        System.out.print("Enter note id: ");
        String text = scanner.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        Note note = service.getNoteById(id);
        if (note == null) {
            System.out.println("No note found with id " + id + ".");
        } else {
            printNote(note);
        }
    }

    private static void updateNote() {
        System.out.print("Enter note id: ");
        String text = scanner.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        Note note = service.getNoteById(id);
        if (note == null) {
            System.out.println("No note found with id " + id + ".");
            return;
        }

        System.out.println("Current note:");
        printNote(note);

        System.out.print("Enter new title (press Enter to keep the old one): ");
        String newTitle = scanner.nextLine().trim();
        if (newTitle.isEmpty()) {
            newTitle = null;
        }

        String newContent = null;
        System.out.print("Do you want to change the content? (y/n): ");
        String answer = scanner.nextLine().trim();
        if (answer.equalsIgnoreCase("y")) {
            System.out.println("Enter new content (press Enter on an empty line to finish):");
            newContent = "";
            String line = scanner.nextLine();
            while (!line.isEmpty()) {
                if (newContent.isEmpty()) {
                    newContent = line;
                } else {
                    newContent = newContent + "\n" + line;
                }
                line = scanner.nextLine();
            }
        }

        if (newTitle == null && newContent == null) {
            System.out.println("Nothing was changed.");
            return;
        }

        Note updatedNote = service.updateNote(id, newTitle, newContent);
        System.out.println("Note updated successfully!");
        printNote(updatedNote);
    }

    private static void deleteNote() {
        System.out.print("Enter note id: ");
        String text = scanner.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        Note note = service.getNoteById(id);
        if (note == null) {
            System.out.println("No note found with id " + id + ".");
            return;
        }

        System.out.print("Are you sure you want to delete \"" + note.getTitle() + "\"? (y/n): ");
        String answer = scanner.nextLine().trim();
        if (answer.equalsIgnoreCase("y")) {
            service.deleteNote(id);
            System.out.println("Note deleted successfully!");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static void viewAllNotes() {
        ArrayList<Note> notes = service.getAllNotes();
        printNoteList(notes);
    }

    private static void printNoteList(ArrayList<Note> notes) {
        if (notes.isEmpty()) {
            System.out.println("No notes to show.");
            return;
        }
        System.out.println(String.format("%-5s %-25s %s", "ID", "Title", "Updated"));
        for (Note note : notes) {
            System.out.println(String.format("%-5d %-25s %s", note.getId(), note.getTitle(), note.getUpdatedAt()));
        }
        System.out.println("Total notes: " + notes.size());
    }

    private static void printNote(Note note) {
        System.out.println("Id      : " + note.getId());
        System.out.println("Title   : " + note.getTitle());
        System.out.println("Content : " + note.getContent());
        System.out.println("Created : " + note.getCreatedAt());
        System.out.println("Updated : " + note.getUpdatedAt());
    }
}
