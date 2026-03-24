package me.sblee.springdeveloper;

//import org.aspectj.apache.bcel.classfile.Code;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuizController {
    @GetMapping("/quiz") // http://localhost.8080/qyuz?code=1
    public ResponseEntity<String> quiz(int code) {
        switch (code) {
            case 1:
                return ResponseEntity.created(null).body("Created!");
                //ok는 200, created는
            case 2:
                return ResponseEntity.badRequest().body("Bad Request");
            default:
                return ResponseEntity.ok().body("ok");
        }
    }

    @PostMapping("/quiz")
    public ResponseEntity<String> quiz2(@RequestBody Code code) {
        switch (code.value()) {
            case 1:
                return ResponseEntity.status(404).body("Forbidden");
            case 2:
                return ResponseEntity.badRequest().body("Bad Request");
            default:
                return ResponseEntity.ok().body("ok");
        }
    }
}

record Code(int value) {}