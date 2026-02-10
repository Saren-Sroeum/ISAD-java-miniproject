package model.dao;

import db.StudentDb;
import model.entities.Student;
import java.util.List;

// Removed 'abstract' so we can actually use it
public class StudentDaoImpl implements StudentDao {

    private final StudentDb studentDb;

    public StudentDaoImpl(StudentDb studentDb) {
        this.studentDb = studentDb;
    }

    @Override
    public Student save(Student student) {
        studentDb.getStudentList().add(student);
        return student;
    }

    @Override
    public List<Student> getAll() {
        return studentDb.getStudentList();
    }

    @Override
    public boolean deleteById(Long id) {
        return studentDb.getStudentList()
                .removeIf(student -> student.getId().equals(id));
    }

    @Override
    public List<Student> searchByName(String name) {
        return studentDb.getStudentList().stream()
                .filter(s -> s.getFullName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @Override
    public Student updateById(Long id, Student student) {
        List<Student> list = studentDb.getStudentList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                // Keep the original ID and CreatedAt, update the rest
                student.setId(id);
                list.set(i, student);
                return student;
            }
        }
        return null;
    }
}