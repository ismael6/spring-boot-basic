package edu.school.test.restapijpa.errorhandler.exception;

public class StudentNotFoundException extends RuntimeException {

    Integer studentId;

    public StudentNotFoundException(Integer id){
        this.studentId = id;
    }

    public Integer getStudentId() {
        return studentId;
    }
}