package app.todo.notepad.Services;

import app.todo.notepad.Entity.Human;
import app.todo.notepad.Entity.Notes;
import app.todo.notepad.Repository.HumanRepository;
import app.todo.notepad.Repository.NotesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class NoteServiceImpl implements NoteService {

    private final NotesRepository notesRepository;
    private final HumanRepository humanRepository;

    NoteServiceImpl(NotesRepository notesRepository, HumanRepository humanRepository) {
        this.notesRepository = notesRepository;
        this.humanRepository = humanRepository;
    }

    @Override
    public ResponseEntity<?> createNote(String email, Notes note) {
        Human human = humanRepository.findByEmail(email);
        note.setHuman(human);
        notesRepository.save(note);
        return ResponseEntity.status(HttpStatus.CREATED).body(notesRepository.findAll());
    }

    @Override
    public ResponseEntity<?> updateNote(String email, Long id, Notes updatedNote) {
        Optional<Notes> note = notesRepository.findById(id);
        if(!note.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        if(note.get().getHuman().getEmail().equals(email)) {
            if (updatedNote.getTitle() != null && !updatedNote.getTitle().isEmpty() && !updatedNote.getTitle().equals(note.get().getTitle())) {
                note.get().setTitle(updatedNote.getTitle());
            }
            if (updatedNote.getContent() != null && !updatedNote.getContent().isEmpty() && !updatedNote.getContent().equals(note.get().getContent())) {
                note.get().setContent(updatedNote.getContent());
            }
            notesRepository.save(note.get());
            return ResponseEntity.status(HttpStatus.OK).body(note);
        }
        return ResponseEntity.notFound().build();
    }

    @Override
    public ResponseEntity<?> getAllNotesFromDb() {
        List<Notes> notes = notesRepository.findAll();
        if (notes.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(notes);
    }

    @Override
    public ResponseEntity<?> getNoteById(Long id) {
        Optional<Notes> note = notesRepository.findById(id);
        if(!note.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(note.get());
    }

    @Override
    public ResponseEntity<?> deteteNotes(Long id, String email) {
        Notes note  = notesRepository.findById(id).get();
        if(note.getHuman().getEmail().equals(email)) {
            notesRepository.delete(note);
            return ResponseEntity.status(HttpStatus.OK).body("Note deleted");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("miss match email and id");
    }
}
