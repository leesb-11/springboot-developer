package me.sblee.springdeveloper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController//데이터를 return하는건 restcontroller

public class TestController {
    @Autowired
    private TestService testService;

    @GetMapping("/test")
    //@ResponseBody
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(testService.getAllMembers());

    }
    @PostMapping("/test")
    public ResponseEntity<Member> createMemebr(@RequestBody Member member) {
        return ResponseEntity.ok(testService.saveMember(member));
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }
}
