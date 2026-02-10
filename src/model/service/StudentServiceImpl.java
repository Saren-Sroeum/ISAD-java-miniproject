package model.service;

import db.StudentDb;
import exception.StudentException;
import mapper.StudentMapper;
import model.dao.StudentDao;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entities.Student;

import java.time.LocalDate;
import java.util.List;


public class StudentServiceImpl implements StudentService{

    private final StudentDao dao;
    private final StudentMapper mapper;

    public StudentServiceImpl(StudentDao dao, StudentMapper mapper){
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {

        if(requestDto.dateOfBirth().isAfter(LocalDate.now().minusYears(4))){
            throw  new StudentException("Student hasn't born yet");
        }

        Student student = mapper.fromStudentRequestDto(requestDto);

        Student saveStudent = dao.save(student);

        return mapper.toStudentResponse(saveStudent);
    }

    @Override
    public List<StudentResponseDto> getAllStudents(int page, int size) {
        return dao.getAll().stream()
                .skip((long) (page - 1) * size)
                .limit(size)
                .map(mapper::toStudentResponse)
                .toList();
    }

    @Override
    public boolean deleteById(Long id){
        return dao.deleteById(id);
    }

    @Override
    public List<StudentResponseDto> searchByName(String name) {
        return dao.searchByName(name).stream()
                .map(mapper::toStudentResponse)
                .toList();
    }

    @Override
    public StudentResponseDto updateById(Long id, StudentRequestDto requestDto) {
        Student studentToUpdate = mapper.fromStudentRequestDto(requestDto);
        Student updatedStudent = dao.updateById(id, studentToUpdate);
        if (updatedStudent == null) {
            throw new StudentException("Student with ID " + id + " not found!");
        }
        return mapper.toStudentResponse(updatedStudent);
    }

}
