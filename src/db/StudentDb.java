package db;

import model.entities.Student;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDb {
    // Made this non-static to match your Controller/Service instantiation
    private final List<Student> studentList;

    public StudentDb() {
        studentList = new ArrayList<>() {{
            add(new Student("Amilia Stomi", Student.Gender.MALE, LocalDate.now().minusYears(21)));
            add(new Student("Kimany San", Student.Gender.MALE, LocalDate.of(2010, 5, 5)));
            add(new Student("Sima Arina", Student.Gender.FEMALE, LocalDate.now().minusYears(18)));
        }};
    }

    public List<Student> getStudentList() {
        return studentList;
    }
}