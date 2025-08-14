package net.javaguides.springboot.controller;

import net.javaguides.springboot.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(value = "/api")
public class StudentController {

   /* @GetMapping("/student")
    public Student getStudent(){
        Student student = new Student(1,"John","Doe");
        return student;
    } */
   @GetMapping("/student")
   public ResponseEntity<Student> getStudent(){
       Student student = new Student(1,"John","Doe");
       return new ResponseEntity<>(student,HttpStatus.OK);
   }

   /* @GetMapping(value = "/students")
    public List<Student> getAllStudents(){
        List<Student> studentList = Arrays.asList(new Student(1, "John", "Doe"),
                new Student(2, "Nitish", "Kumar"),
                new Student(3, "Mohd", "Siraj"));
            return studentList;
    } */

    @GetMapping(value = "/students")
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> studentList = Arrays.asList(new Student(1, "John", "Doe"),
                new Student(2, "Nitish", "Kumar"),
                new Student(3, "Mohd", "Siraj"));
        return ResponseEntity.ok().header("custom-header","Ghouse").body(studentList);
    }

    @GetMapping(value ="/students/{studentId}")
    public Student pathVariable(@PathVariable("studentId") int id){
        Student student = new Student(id,"Mohan","Kumar");
        return student;
    }
    @GetMapping(value = "/students/{id}/{firstName}")
    public Student pathVariable2(@PathVariable int id,@PathVariable String firstName){
        Student student = new Student(id, firstName,"Patel");
        return student;
    }

    @GetMapping("/students/{id}/{firstName}/{lastName}")
    public Student pathVariable3(@PathVariable int id, @PathVariable String firstName, @PathVariable String lastName){
        Student student = new Student(id,firstName,lastName);
        return  student;
    }

    //http://localhost:9090/api/students/query?id=1
    @GetMapping("/students/query")
    public  Student queryParam(@RequestParam int id){
        Student student = new Student(id, "John","Marathon");
        return student;
    }

    //http://localhost:9090/api/students/query2?id=3&firstName=Ramesh&lastName=fadtare
    @GetMapping("/students/query2")
    public Student queryParam2(@RequestParam int id,@RequestParam String firstName,@RequestParam String lastName){
        Student student = new Student(id, firstName,lastName);
        return student;
    }

  /*  @PostMapping("/student")
    @ResponseStatus(HttpStatus.CREATED)
    //@RequestBody: retrives the JSON from req body and it automatically converts json into java object
    //it internally uses spring provided http message converters to automatically convert json into java object
    public Student addStudent(@RequestBody Student student){
        System.out.println(student.getId()+"|"+student.getFirstName()+"|"+student.getLastName());
        return student;
    } */

    @PostMapping("/student")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        System.out.println(student.getId()+"|"+student.getFirstName()+"|"+student.getLastName());
        return new ResponseEntity<>(student,HttpStatus.CREATED);
    }

    /* @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id,@RequestBody Student student){
        return new Student(id,student.getFirstName(),student.getLastName());
    } */

    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id,@RequestBody Student student){
        return ResponseEntity.ok(new Student(id, student.getFirstName(), student.getLastName()));
    }


   /* @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id){
        return "Student Deleted whose id is : "+id;
    } */

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
        return  ResponseEntity.ok("Student Deleted whose id is : "+id);
    }
}
