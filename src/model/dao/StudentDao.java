package model.dao;

import model.entities.Student;

import java.util.List;

public interface StudentDao {

    Student save(Student student);

    List<Student> getAll();

    boolean deleteById(Long id);

    List<Student> searchByName(String name);

    Student updateById(Long id, Student student);
}


