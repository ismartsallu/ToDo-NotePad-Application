package app.todo.notepad.Services;


import app.todo.notepad.Entity.Human;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface HumanService {

    ResponseEntity<?> saveHuman(Human human);

    ResponseEntity<String> updateHumanData(String email, Human human);

    ResponseEntity<List<Human>> getHumans();

    ResponseEntity<?> getHumanByMobileNumber(String email);

    ResponseEntity<?> deleteHUmanData(String email);
}
