package org.example.frontend;

import org.example.backend.common.StringCommon;
import org.example.backend.controller.AccountController;
import org.example.backend.controller.LectuterController;
import org.example.backend.controller.MajorController;
import org.example.backend.controller.StudentController;
import org.example.entity.Account;
import org.example.entity.Lecturer;
import org.example.entity.Major;
import org.example.entity.Student;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import static java.util.Date.*;

public class MenuFunction {
    private AccountController accountController;
    private LectuterController lectuterController;
    private MajorController majorController;
    private StudentController studentController;

    Scanner scanner;

    public MenuFunction(){
        this.scanner = new Scanner(System.in);

        this.accountController = new AccountController();
        this.lectuterController = new LectuterController();
        this.majorController = new MajorController();
        this.studentController = new StudentController();
    }
    public void menu() {
        while (true) {
            System.out.println("+--------------------------------------------------+");
            System.out.println("|              MỜI BẠN CHỌN CHỨC NĂNG             |");
            System.out.println("+--------------------------------------------------+");
            System.out.println("| 1. Xem danh sách thông tin sinh viên             |");
            System.out.println("| 2. Thêm sinh viên mới                            |");
            System.out.println("| 3. Cấp phát chuyên ngành cho sinh viên           |");
            System.out.println("| 4. Xóa sinh viên theo ID                         |");
            System.out.println("| 5. Tìm kiếm sinh viên theo chuyên ngành          |");
            System.out.println("| 6. Tìm kiếm giảng viên theo ID                   |");
            System.out.println("| 7. Chức năng kiểm tra Password                   |");
            System.out.println("| 8. Exit                                          |");
            System.out.println("+--------------------------------------------------+");
            System.out.print("Mời bạn chọn: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    this.findAllStudent();
                    break;
                case "2":
                    this.createStudent();
                    break;
                case "3":
                    this.addMajorToStudent();
                    break;
                case "4":
                    this.deleteStudent();
                    break;
                case "5":
                    this.findStudentByMajor();
                    break;
                case "6":
                    this.findTeacherById();
                    break;
                case "7":
                    this.checkPassword();
                    break;
                case "8":
                    System.out.println("Thoát chương trình!");
                    return;
                default:
                    System.out.println("Chọn sai! Chọn lại!");
            }
        }
    }

    private void findAllStudent() {
        System.out.println("==== DANH SÁCH THÔNG TIN SINH VIÊN ====");
        List<Student> students = studentController.findStudentAll();
        System.out.println("+-----+-------------------------+-------------------------+-------------------------+-----------------------------------+");
        System.out.printf("|%5s|%25s|%25s|%25s|%35s|\n", "ID", "Ho va ten", "Email", "Ngay sinh", "Chuyen nganh");
        System.out.println("+-----+-------------------------+-------------------------+-------------------------+-----------------------------------+");
        for (Student std : students) {
            System.out.printf("|%5s|%25s|%25s|%25s|%35s|\n", std.getId(), std.getFullName(), std.getEmail(), std.getDateOfBirth(), std.getMajor().getMajorName());
        }
        System.out.println("+-----+-------------------------+-------------------------+-------------------------+-----------------------------------+");
    }

    private void createStudent() {
        System.out.println("==== THEM SINH VIEN MOI ====");

        String fullName;
        while (true) {
            System.out.print("Nhap ho va ten: ");
            fullName = scanner.nextLine();

            if (fullName.trim().isEmpty()) {
                System.out.println("Ho va ten khong duoc de trong!");
                continue;
            }
            break;
        }

        String email;
        while (true) {
            System.out.print("Nhap email: ");
            email = scanner.nextLine();

            if (!email.matches(StringCommon.EMAIL_REGEX)) {
                System.out.println("Email khong dung dinh dang!");
                continue;
            }

            if (accountController.checkEmailExists(email, null)) {
                System.out.println("Email nay da ton tai!");
                continue;
            }
            break;
        }

        Date dateOfBirth;
        while (true) {
            System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
            String date = scanner.nextLine();

            try {
                dateOfBirth = java.sql.Date.valueOf(date);
                break;
            } catch (Exception e) {
                System.out.println("Ngay sinh khong dung dinh dang!");
            }
        }

        List<Major> majors = majorController.findMajorAll();
        System.out.println("==== DANH SACH CHUYEN NGANH ====");
        System.out.println("+-----+-------------------------+");
        System.out.printf("|%5s|%25s|\n", "ID", "Chuyen nganh");
        System.out.println("+-----+-------------------------+");
        for (Major major : majors) {
            System.out.printf("|%5s|%25s|\n", major.getId(), major.getMajorName());
        }
        System.out.println("+-----+-------------------------+");

        int majorId;
        while (true) {
            System.out.print("Chon id chuyen nganh: ");
            String input = scanner.nextLine();

            if (!input.matches(StringCommon.NUMBER_REGEX)) {
                System.out.println("Vui long nhap so!");
                continue;
            }

            majorId = Integer.parseInt(input);

            if (!majorController.checkIdMajorExists(majorId)) {
                System.out.println("Chuyen nganh nay khong ton tai!");
                continue;
            }
            break;
        }

        boolean isCreated = studentController.createStudent(fullName, email, dateOfBirth, majorId);
        if (isCreated) {
            System.out.println("Them sinh vien thanh cong!");
        } else {
            System.out.println("Them sinh vien that bai!");
        }
    }

    private void addMajorToStudent() {
        System.out.println("==== CAP NHAT CHUYÊN NGÀNH CHO SINH VIÊN ====");
        List<Student> students = studentController.findStudentAll();
        System.out.println("+-----+-------------------------+");
        System.out.printf("|%5s|%25s|\n", "ID", "Ho va ten");
        System.out.println("+-----+-------------------------+");
        for (Student std : students) {
            System.out.printf("|%5s|%25s|\n", std.getId(), std.getFullName());
        }
        System.out.println("+-----+-------------------------+");

        while (true){
            String studentId;
            System.out.print("Chon id sinh vien de cap nhat: ");
            studentId = scanner.nextLine();

            if (!studentId.matches(StringCommon.NUMBER_REGEX)){
                System.err.println("Vui long nhap so !!!");
                continue;
            }

            int id = Integer.parseInt(studentId);

            if (!studentController.checkIdStudentExists(id)) {
                System.err.println("ID này khong tồn tại");
                continue;
            }

            List<Major> majors = majorController.findMajorAll();
            System.out.println("+-----+-------------------------+");
            System.out.printf("|%5s|%25s|\n", "ID", "Chuyen nganh");
            System.out.println("+-----+-------------------------+");
            for (Major major : majors){
                System.out.printf("|%5s|%25s|\n", major.getId(), major.getMajorName());
            }
            System.out.println("+-----+-------------------------+");

            while (true) {
                System.out.print("Chon id chuyen nganh: ");
                String majorId = scanner.nextLine();
                if (!majorId.matches(StringCommon.NUMBER_REGEX)) {
                    System.out.println("Vui long nhap so !!!");
                    continue;
                }
                int idMajor = Integer.parseInt(majorId);
                if (!majorController.checkIdMajorExists(idMajor)) {
                    System.out.println("ID chuyen nganh nay khong ton tai");
                    continue;
                }

                boolean isUpdated =
                        studentController.updateStudentMajor(id, idMajor);
                if (isUpdated) {
                    System.out.println("Cap nhat chuyen nganh thanh cong!");
                } else {
                    System.out.println("Cap nhat chuyen nganh that bai!");
                }
                return;
            }
        }
    }

    private void deleteStudent() {
        System.out.println("==== XÓA SINH VIÊN THEO ID ====");
        List<Student> students = studentController.findStudentAll();
        System.out.println("+-----+-------------------------+");
        System.out.printf("|%5s|%25s|\n", "ID", "Ho va ten");
        System.out.println("+-----+-------------------------+");
        for (Student std : students) {
            System.out.printf("|%5s|%25s|\n", std.getId(), std.getFullName());
        }
        System.out.println("+-----+-------------------------+");

        while (true){
            String studentId;
            System.out.print("Chon id sinh vien de xoa: ");
            studentId = scanner.nextLine();

            if (!studentId.matches(StringCommon.NUMBER_REGEX)){
                System.err.println("Vui long nhap so !!!");
                continue;
            }

            int id = Integer.parseInt(studentId);

            if (!studentController.checkIdStudentExists(id)) {
                System.err.println("ID này khong tồn tại");
                continue;
            }

            boolean isDeleted = studentController.deleteStudentById(id);

            if (isDeleted) {
                System.out.println("Xoa sinh vien thanh cong!");
            } else {
                System.out.println("Xoa sinh vien that bai!");
            }

            break;
        }
    }

    private void findStudentByMajor() {
        System.out.println("==== TÌM KIẾM SINH VIÊN THEO CHUYÊN NGÀNH ====");
        List<Major> majors = majorController.findMajorAll();
        System.out.println("+-----+-------------------------+");
        System.out.printf("|%5s|%25s|\n", "ID", "Chuyen nganh");
        System.out.println("+-----+-------------------------+");
        for (Major major : majors){
            System.out.printf("|%5s|%25s|\n", major.getId(), major.getMajorName());
        }
        System.out.println("+-----+-------------------------+");


        while (true) {
            String majorId;
            System.out.print("Nhap id chuyen nganh can tim kiem: ");
            majorId = scanner.nextLine();

            if (!majorId.matches(StringCommon.NUMBER_REGEX)){
                System.err.println("Vui long nhap so !!!");
                continue;
            }

            int id = Integer.parseInt(majorId);

            if (!majorController.checkIdMajorExists(id)) {
                System.err.println("Chuyen nganh này khong tồn tại");
                continue;
            }

            System.out.println("==== DANH SÁCH THÔNG TIN SINH VIÊN ====");
            List<Student> students = studentController.findStudentByMajor(id);
            System.out.println("+-----+-------------------------+-------------------------+-------------------------+-----------------------------------+");
            System.out.printf("|%5s|%25s|%25s|%25s|%35s|\n", "ID", "Ho va ten", "Email", "Ngay sinh", "Chuyen nganh");
            System.out.println("+-----+-------------------------+-------------------------+-------------------------+-----------------------------------+");
            for (Student std : students) {
                System.out.printf("|%5s|%25s|%25s|%25s|%35s|\n", std.getId(), std.getFullName(), std.getEmail(), std.getDateOfBirth(), std.getMajor().getMajorName());
            }
            System.out.println("+-----+-------------------------+-------------------------+-------------------------+-----------------------------------+");
            break;
        }
    }

    private void findTeacherById() {
        System.out.println("==== TÌM KIẾM GIẢNG VIÊN THEO ID ====");
        while (true) {
            String teacherId;
            System.out.print("Nhap id giao vien can tim kiem: ");
            teacherId = scanner.nextLine();

            if (!teacherId.matches(StringCommon.NUMBER_REGEX)){
                System.err.println("Vui long nhap so !!!");
                continue;
            }

            int id = Integer.parseInt(teacherId);

            if (!lectuterController.checkIdIdTeacherExists(id)) {
                System.err.println("Id khong ton tai này khong tồn tại");
                continue;
            }

            System.out.println("==== DANH SÁCH THÔNG TIN GIANG VIEN ====");
            List<Lecturer> lecturers = lectuterController.findTeacherById(id);
            System.out.println("+-----+-------------------------+-------------------------+-------------------------+");
            System.out.printf("|%5s|%25s|%25s|%25s\n", "ID", "Ho va ten", "Email", "Ten khoa");
            System.out.println("+-----+-------------------------+-------------------------+-------------------------+");
            for (Lecturer lec : lecturers) {
                System.out.printf("|%5s|%25s|%25s|%25s\n", lec.getId(), lec.getFullName(), lec.getEmail(), lec.getDepartment());
            }
            System.out.println("+-----+-------------------------+-------------------------+-------------------------+");
            break;
        }
    }

    private void checkPassword() {
        System.out.println("==== KIỂM TRA PASSWORD ====");
        System.out.print("Nhập Password: ");
        String password = scanner.nextLine();

        if (password.matches(StringCommon.PASS_REGEX)) {
            System.out.println("Password hợp lệ!");
        } else {
            System.out.println("Password không hợp lệ!");
        }
    }
//    ================== regex ===================

}