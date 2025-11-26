package edu.school.test.restapijpa.controller;

import edu.school.test.restapijpa.model.StudentModel;
import edu.school.test.restapijpa.service.StudentService;
import edu.school.test.restapijpa.validator.StudentValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentValidator studentValidator;

    @Autowired
    private StudentService studentService;

    @GetMapping()
    public ResponseEntity<List<StudentModel>> getStudents(){
        return new ResponseEntity(studentService.getAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentModel> getStudent(@PathVariable Integer id){
        return new ResponseEntity(studentService.findStudentByIdNotNull(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Integer> postStudent(@Valid @RequestBody StudentModel student){
        studentValidator.validateUniqueName(student);
        return new ResponseEntity(studentService.createStudent(student), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Integer> putStudent(@RequestBody StudentModel student){
        StudentModel existingStudent = null;
        if(student.getId() != null) {
            existingStudent = studentService.findStudentByIdAllowNull(student.getId());
        }
        HttpStatus httpStatus = HttpStatus.OK;
        if(existingStudent == null){
            studentValidator.validateUniqueName(student);
            httpStatus = HttpStatus.CREATED;
        }
        return new ResponseEntity(studentService.createStudent(student), httpStatus);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }
}
