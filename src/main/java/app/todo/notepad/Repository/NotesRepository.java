package app.todo.notepad.Repository;

import app.todo.notepad.Entity.Notes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotesRepository extends JpaRepository<Notes,Long> {
}
