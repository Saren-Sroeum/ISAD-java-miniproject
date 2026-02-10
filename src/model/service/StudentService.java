package model.service;

import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(StudentRequestDto requestDto);

//    List<StudentResponseDto> getAllStudents();
    List<StudentResponseDto> getAllStudents(int page, int size);

    boolean deleteById(Long id);

    List<StudentResponseDto> searchByName(String name);

    StudentResponseDto updateById(Long id, StudentRequestDto requestDto);
}
