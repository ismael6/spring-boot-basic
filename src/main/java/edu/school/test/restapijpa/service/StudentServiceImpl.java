package edu.school.test.restapijpa.service;

import edu.school.test.restapijpa.domain.Student;
import edu.school.test.restapijpa.errorhandler.exception.StudentNotFoundException;
import edu.school.test.restapijpa.mapper.StudentMapper;
import edu.school.test.restapijpa.model.StudentModel;
import edu.school.test.restapijpa.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentModel findStudentByIdNotNull(Integer id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return studentMapper.domainToModel(student);
    }

    @Override
    public StudentModel findStudentByIdAllowNull(Integer id) {
        return studentMapper.domainToModel(studentRepository.findById(id).orElse(null));
    }

    @Override
    public List<StudentModel> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::domainToModel)
                .collect(Collectors.toList());
    }

    @Override
    public Integer createStudent(StudentModel student) {
        Student newStudent  = studentRepository.save(studentMapper.modelToDomain(student));
        return newStudent.getId();
    }

    @Override
    public void deleteStudent(Integer studentId) {
        StudentModel student = new StudentModel();
        student.setId(studentId);
        studentRepository.delete(studentMapper.modelToDomain(student));
    }
}
