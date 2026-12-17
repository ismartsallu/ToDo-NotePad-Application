package app.todo.notepad.Services;

import app.todo.notepad.Entity.Human;
import app.todo.notepad.Repository.HumanRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HumanServiceImpl implements HumanService {

    private  final HumanRepository  humanRepository;


    HumanServiceImpl(HumanRepository humanRepository) {
        this.humanRepository = humanRepository;
    }



    @Override
    public ResponseEntity<?> saveHuman(Human human) {
        if(humanRepository.existsByEmail(human.getEmail())){
            return new ResponseEntity<>("Human already exists", HttpStatus.CONFLICT);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(humanRepository.save(human));
    }

    @Override
    public ResponseEntity<String> updateHumanData(String email, Human human) {
        try {
            // Find existing human by email
            Human existingHuman = humanRepository.findByEmail(email);
            if (existingHuman == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Human not found with email: " + email);
            }

            boolean isUpdated = false;

            // Update email if provided, valid, and different from current
            if (human.getEmail() != null && !human.getEmail().isEmpty()
                    && !human.getEmail().equals(existingHuman.getEmail())) {

                // Check if new email is not already taken by another user
                Human humanWithNewEmail = humanRepository.findByEmail(human.getEmail());
                if (humanWithNewEmail != null && !humanWithNewEmail.getId().equals(existingHuman.getId())) {
                    return ResponseEntity.status(HttpStatus.CONFLICT)
                            .body("Email already exists: " + human.getEmail());
                }

                existingHuman.setEmail(human.getEmail());
                isUpdated = true;
            }

            // Update name if provided and not empty
            if (human.getName() != null && !human.getName().isEmpty()
                    && !human.getName().equals(existingHuman.getName())) {
                existingHuman.setName(human.getName());
                isUpdated = true;
            }

            // Update password if provided and not empty
            if (human.getPassword() != null && !human.getPassword().isEmpty()) {
                existingHuman.setPassword(human.getPassword());
                isUpdated = true;
            }

            // Save only if something was actually updated
            if (isUpdated) {
                humanRepository.save(existingHuman);
                return ResponseEntity.status(HttpStatus.OK)
                        .body("Human updated successfully");
            } else {
                return ResponseEntity.status(HttpStatus.OK)
                        .body("No changes detected");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating human: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<List<Human>> getHumans() {
        List<Human> humans = humanRepository.findAll();
        if(humans.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.status(HttpStatus.OK).body(humans);
    }

    @Override
    public ResponseEntity<?> getHumanByMobileNumber(String email) {
        Human human = humanRepository.findByEmail(email);
        if(human == null){
            return new ResponseEntity<>("Human Not Found", HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.OK).body(human);
    }

    @Override
    public ResponseEntity<?> deleteHUmanData(String email) {
        if (!humanRepository.existsByEmail(email)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Human not found with email: " + email);
        }
        humanRepository.deleteByEmail(email);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
