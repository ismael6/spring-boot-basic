package edu.school.test.restapijpa.service;

import edu.school.test.restapijpa.model.StudentModel;

import java.util.List;

public interface StudentService {

    StudentModel findStudentByIdNotNull(Integer id);

    StudentModel findStudentByIdAllowNull(Integer id);

    List<StudentModel> getAllStudents();

    Integer createStudent(StudentModel student);

    void deleteStudent(Integer studentId);
}
