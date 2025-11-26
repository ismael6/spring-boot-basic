package edu.school.test.restapijpa.errorhandler.exception;

public class StudentNameExistsException extends RuntimeException{

    private String name;

    public StudentNameExistsException(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
