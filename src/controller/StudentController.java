package controller;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.service.StudentService;
import view.StudentView;

import java.util.List;

public class StudentController {

    private final StudentView view;
    private final StudentService service;

    public StudentController(StudentView view, StudentService service) {
        this.view = view;
        this.service = service;
    }

    public void create() {
        try {
            StudentRequestDto request = view.displayStudentCreateDto();

            StudentResponseDto response = service.createStudent(request);

            view.displaySingleStudent(response);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
    }


    public void showAll() {
        try {

            int page = view.showPageInput();
            int size = view.showSizeInput();

            List<StudentResponseDto> students = service.getAllStudents(page, size);

            if (students.isEmpty()) {
                    System.out.println("(!) No records found on page " + page);
            } else {
                view.displayStudentList(students);
            }
        } catch (Exception e) {
            System.out.println("(!) Error displaying students: " + e.getMessage());
        }
    }

    public void delete() {
        try {
            Long id = view.showIdInput();
            boolean deleted = service.deleteById(id);

            if (deleted) {
                System.out.println("[+] Removed successfully");
            } else {

                System.out.println("(!) Failed to remove: Student ID not found.");
            }
        } catch (Exception e) {
            System.out.println("(!) Error during deletion: " + e.getMessage());
        }
    }


    public void searchByName() {
        String name = view.showNameInput();

        List<StudentResponseDto> list = service.searchByName(name);

        if (list.isEmpty()) {
            System.out.println("(!) No student found with name: " + name);
        } else {
            view.displayStudentList(list);
        }
    }

    public void update() {
        try {
            Long id = view.showIdInput();

            System.out.println("--- Entering New Data ---");
            StudentRequestDto updateRequest = view.displayStudentCreateDto();

            StudentResponseDto response = service.updateById(id, updateRequest);

            System.out.println("[+] Updated successfully!");
            view.displaySingleStudent(response);

        } catch (StudentException e) {

            System.out.println("(!) Business Error: " + e.getMessage());
        } catch (Exception e) {

            System.out.println("(!) System Error: " + e.getMessage());
        }
    }

    public void run() {
        while (true) {
            int option = view.showMenuAndGetOption();

            switch (option) {
                case 1 -> create();
                case 2 -> showAll();
                case 3 -> delete();
                case 4 -> searchByName();
                case 5 -> update();
                case 0 -> {
                    System.out.print("Exiting");
                    for (int i = 0; i < 3; i++) {
                        try {
                            Thread.sleep(300);
                            System.out.print(".");
                        } catch (Exception e) {
                        }
                    }
                    System.exit(0);
                }
                default -> System.out.println("(!) Invalid option. Try again.");
            }
        }
    }
}