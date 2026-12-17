package app.todo.notepad.Controller;

import app.todo.notepad.Entity.Notes;
import app.todo.notepad.Services.NoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/note")
public class NotesController {

    private final NoteService noteService;

    public NotesController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping("/save-note/{email}")
    public ResponseEntity<?> saveNote(
            @PathVariable String email,
            @RequestBody Notes note
    ) {
        return noteService.createNote(email, note);
    }

    @PutMapping("/change/{id}/{email}")
    public ResponseEntity<?> changeNote(
            @PathVariable String email,
            @PathVariable Long id,
            @RequestBody Notes updatedNote
    ) {
        return noteService.updateNote(email, id, updatedNote);
    }

    @GetMapping("/get-all-notes")
    public ResponseEntity<?> getAllNotes() {
        return noteService.getAllNotesFromDb();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getNoteById(@PathVariable Long id) {
        return noteService.getNoteById(id);
    }

    @DeleteMapping("/delete/{id}/{email}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id, @PathVariable String email) {
        return noteService.deteteNotes(id, email);
    }
}
