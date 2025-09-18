package com.example.demo.test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {
    @GetMapping("/test")
    public ResponseEntity<TestDTO> test(@RequestParam ("name") String name,@RequestParam("op")int op){
        TestDTO testDTO = new TestDTO();
        testDTO.setName(name);
        testDTO.setOp(op);
        return ResponseEntity.ok(testDTO);
    }

    @PostMapping("/test")
    public ResponseEntity<TestDTO> test2(@RequestBody TestDTO testDTO){
        if(testDTO.getName().equals("plus")){
            testDTO.setOp(testDTO.getOp()+1);
        }
        else if(testDTO.getName().equals("minus")){
            testDTO.setOp(testDTO.getOp()-1);
        }
        else{
            testDTO.setOp(0);
        }
        testDTO.setName("complete");
        return new ResponseEntity<>(testDTO, HttpStatus.OK);
    }
    @DeleteMapping("/test/{id}")
    public ResponseEntity<Integer> test3(@PathVariable int id){
        return ResponseEntity.ok(id);
    }



}
