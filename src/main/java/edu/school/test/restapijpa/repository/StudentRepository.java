package edu.school.test.restapijpa.repository;

import edu.school.test.restapijpa.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findByName(String name);
}
