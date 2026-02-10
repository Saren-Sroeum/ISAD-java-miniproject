package view;

import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.service.StudentServiceImpl;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StudentView {

    private static final Scanner scanner = new Scanner(System.in);

    public StudentRequestDto displayStudentCreateDto() {
        System.out.print("[+] Enter full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("[+] Enter Gender: ");
        String gender = scanner.nextLine();

        System.out.print("[+] Enter Date of Birth(Format yyy-MM-dd): ");
        String dob = scanner.nextLine();
        String[] parts = dob.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);
        LocalDate dateOfBirth = LocalDate.of(year, month, day);

        return new StudentRequestDto(
                fullName, gender, dateOfBirth
        );

    }

    public void displaySingleStudent(StudentResponseDto responseDto){

        Table table = new Table(4, BorderStyle.CLASSIC);

        table.addCell("ID");
        table.addCell("FullName");
        table.addCell("Gender");
        table.addCell("Date of Birth");

        table.addCell(responseDto.id().toString());
        table.addCell(responseDto.fullName());
        table.addCell(responseDto.gender());
        table.addCell(responseDto.dateOfBirth().toString());

        System.out.println(table.render());
    }

    public void displayStudentList(List<StudentResponseDto> students){
        Table table = new Table(
                4, BorderStyle.CLASSIC
        );
        String[] columns = {"ID", "FullName", "Gender", "Date of Birth"};
        for (String column: columns){
            table.addCell(column);
        };

        students.forEach(student -> {
            table.addCell(student.id().toString());
            table.addCell(student.fullName());
            table.addCell(student.gender());
            table.addCell(student.dateOfBirth().toString());

        });
        System.out.println(table.render());
    }

    public Long showIdInput() {
        while (true) {
            try {
                System.out.print("[+] Enter Student ID: ");
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("(!) Error: Please enter a valid numeric ID.");
            }
        }
    }

    public int showPageInput() {
        System.out.print("[+] Enter Page Number: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public int showSizeInput() {
        System.out.print("[+] Enter Page Size: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String showNameInput() {
        System.out.print("[+] Enter Name to search: ");
        return scanner.nextLine();
    }

    public int showMenuAndGetOption() {
        while (true) {
            try {
                System.out.println("""
                        1. Create
                        2. Display All Students
                        3. Remove Student
                        4. Search By Name
                        5. Update By Id
                        0. Exit""");
                System.out.print("Choose an option: ");
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("(!) Invalid input. Please enter a number (0-5).");
            }
        }
    }
}