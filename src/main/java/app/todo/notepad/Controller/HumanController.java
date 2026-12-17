package app.todo.notepad.Controller;

import app.todo.notepad.Entity.Human;
import app.todo.notepad.Services.HumanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/human")
public class HumanController {

    private final HumanService humanService;

    public HumanController(HumanService humanService) {
        this.humanService = humanService;
    }

    @PostMapping("/save-human")
    public ResponseEntity<?> saveNewHuman(@RequestBody Human human){
        return humanService.saveHuman(human);
    }

    @PutMapping("/change-human/{email}")
    public ResponseEntity<String> changeHuman(@PathVariable String email, @RequestBody Human human){
        return humanService.updateHumanData(email, human);
    }

    @GetMapping("/get-all-humans")
    public ResponseEntity<List<Human>> getAllHumans(){
        return humanService.getHumans();
    }

    @GetMapping("/get/{mobileNumber}")
    public ResponseEntity<?> getHuman(@PathVariable String mobileNumber){
        return humanService.getHumanByMobileNumber(mobileNumber);
    }

    @DeleteMapping("/delete/{mobileNumber}")
    public ResponseEntity<?> deleteHuman(@PathVariable String mobileNumber){
        return humanService.deleteHUmanData(mobileNumber);
    }
}
