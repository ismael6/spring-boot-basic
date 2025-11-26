package edu.school.test.restapijpa.mapper;

import edu.school.test.restapijpa.domain.Student;
import edu.school.test.restapijpa.model.StudentModel;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper implements Mapper <Student, StudentModel> {

    @Override
    public StudentModel domainToModel(Student student) {
        if(student == null){
            return null;
        }
        StudentModel studentModel = new StudentModel();
        studentModel.setId(student.getId());
        studentModel.setName(student.getName());
        studentModel.setAge(student.getAge());
        return studentModel;
    }

    @Override
    public Student modelToDomain(StudentModel studentModel) {
        if(studentModel == null){
            return null;
        }
        Student student = new Student();
        student.setId(studentModel.getId());
        student.setName(studentModel.getName());
        student.setAge(studentModel.getAge());
        return student;
    }
}
