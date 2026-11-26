package service;

import model.Note;
import repository.NoteRepository;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class NoteService {
    private NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    private String getCurrentTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return LocalDateTime.now().format(formatter);
    }

    public Note createNote(String title, String content) {
        int id = repository.generateId();
        String createdAt = getCurrentTime();
        String updatedAt = createdAt;
        Note note = new Note(id, title, content, createdAt, updatedAt);
        repository.save(note);
        return note;
    }

    public Note getNoteById(int id) {
        return repository.findById(id);
    }

    public Note updateNote(int id, String title, String content) {
        Note note = repository.findById(id);
        if (note == null) {
            return null;
        }
        if (title != null) {
            note.setTitle(title);
        }
        if (content != null) {
            note.setContent(content);
        }
        note.setUpdatedAt(getCurrentTime());
        return note;
    }

    public ArrayList<Note> getAllNotes() {
        return new ArrayList<>(repository.findAll());
    }

    public boolean deleteNote(int id) {
        Note note = repository.findById(id);
        if (note == null) {
            return false;
        }
        repository.delete(note);
        return true;
    }
}
