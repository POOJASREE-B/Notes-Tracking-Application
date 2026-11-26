cdpackage repository;

import model.Note;
import java.util.ArrayList;

public class NoteRepository {
    private ArrayList<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public int generateId() {
        int id = nextId;
        nextId++;
        return id;
    }

    public void save(Note note) {
        notes.add(note);
    }

    public Note findById(int id) {
        for (Note note : notes) {
            if (note.getId() == id) {
                return note;
            }
        }
        return null;
    }

    public void delete(Note note) {
        notes.remove(note);
    }

    public ArrayList<Note> findAll() {
        return notes;
    }
}
