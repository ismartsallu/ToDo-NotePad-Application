package app.todo.notepad.Repository;

import app.todo.notepad.Entity.Human;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HumanRepository extends JpaRepository<Human, Long> {
    Human findByEmail(String email);

    boolean existsByEmail(String email);

    Object deleteByEmail(String email);
}
