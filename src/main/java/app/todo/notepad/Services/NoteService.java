package app.todo.notepad.Services;

import app.todo.notepad.Entity.Notes;
import org.springframework.http.ResponseEntity;

public interface NoteService {

    ResponseEntity<?> createNote(String email, Notes note);

    ResponseEntity<?> updateNote(String email, Long id, Notes updatedNote);

    ResponseEntity<?> getAllNotesFromDb();

    ResponseEntity<?> getNoteById(Long id);

    ResponseEntity<?> deteteNotes(Long id, String email);
}
