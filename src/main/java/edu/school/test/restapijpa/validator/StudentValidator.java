package edu.school.test.restapijpa.validator;

import edu.school.test.restapijpa.errorhandler.exception.StudentNameExistsException;
import edu.school.test.restapijpa.model.StudentModel;
import edu.school.test.restapijpa.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentValidator {

    @Autowired
    private StudentRepository studentRepository;

    public void validateUniqueName(StudentModel studentModel) {
        if(studentRepository.findByName(studentModel.getName()) != null){
            throw new StudentNameExistsException(studentModel.getName());
        }
    }
}
