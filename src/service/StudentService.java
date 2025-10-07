package service;

import entity.Student;
import repository.StudentRepository;
import util.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Service class cho Student
 * Xử lý business logic liên quan đến sinh viên
 */
public class StudentService {
    private StudentRepository studentRepository;
    private Scanner scanner;

    public StudentService() {
        this.studentRepository = new StudentRepository();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Thêm sinh viên mới
     */
    public void addStudent() {
        System.out.println("\n=== THÊM SINH VIÊN MỚI ===");
        
        String studentId = getValidInput("Nhập mã sinh viên: ", InputValidator::isValidId);
        if (studentId == null) return;
        
        // Kiểm tra sinh viên đã tồn tại chưa
        if (studentRepository.findById(studentId) != null) {
            System.out.println("Sinh viên với mã " + studentId + " đã tồn tại!");
            return;
        }
        
        String fullName = getValidInput("Nhập họ tên: ", InputValidator::isValidName);
        if (fullName == null) return;
        
        LocalDate dateOfBirth = getValidDateInput("Nhập ngày sinh (dd/MM/yyyy): ");
        if (dateOfBirth == null) return;
        
        String gender = getValidInput("Nhập giới tính (Male/Female/Other): ", InputValidator::isValidGender);
        if (gender == null) return;
        
        String phone = getValidInput("Nhập số điện thoại: ", InputValidator::isValidPhone);
        if (phone == null) return;
        
        String email = getValidInput("Nhập email: ", InputValidator::isValidEmail);
        if (email == null) return;
        
        System.out.print("Nhập địa chỉ: ");
        String address = scanner.nextLine();
        
        System.out.print("Nhập mã khoa: ");
        String departmentId = scanner.nextLine();
        
        LocalDate enrollmentDate = LocalDate.now();
        
        System.out.print("Nhập trạng thái (active/suspended/graduated/dropped): ");
        String status = scanner.nextLine();
        if (!InputValidator.isValidStudentStatus(status)) {
            status = "active";
        }
        
        double gpa = 0.0;
        System.out.print("Nhập GPA (0.0-4.0): ");
        try {
            gpa = Double.parseDouble(scanner.nextLine());
            if (!InputValidator.isValidGPA(gpa)) {
                gpa = 0.0;
            }
        } catch (NumberFormatException e) {
            gpa = 0.0;
        }
        
        Student student = new Student(studentId, fullName, dateOfBirth, gender, phone, email, 
                                     address, departmentId, enrollmentDate, status, gpa);
        
        if (studentRepository.addStudent(student)) {
            System.out.println("Thêm sinh viên thành công!");
        } else {
            System.out.println("Lỗi khi thêm sinh viên!");
        }
    }

    /**
     * Cập nhật thông tin sinh viên
     */
    public void updateStudent() {
        System.out.println("\n=== CẬP NHẬT THÔNG TIN SINH VIÊN ===");
        
        String studentId = getValidInput("Nhập mã sinh viên cần cập nhật: ", InputValidator::isValidId);
        if (studentId == null) return;
        
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            System.out.println("Không tìm thấy sinh viên với mã " + studentId);
            return;
        }
        
        System.out.println("Thông tin hiện tại:");
        System.out.println(student);
        
        System.out.println("\nNhập thông tin mới (Enter để giữ nguyên):");
        
        System.out.print("Họ tên [" + student.getFullName() + "]: ");
        String fullName = scanner.nextLine();
        if (!InputValidator.isEmpty(fullName) && InputValidator.isValidName(fullName)) {
            student.setFullName(fullName);
        }
        
        System.out.print("Ngày sinh [" + student.getDateOfBirth() + "] (dd/MM/yyyy): ");
        String dateStr = scanner.nextLine();
        if (!InputValidator.isEmpty(dateStr)) {
            LocalDate dateOfBirth = InputValidator.parseDate(dateStr);
            if (dateOfBirth != null) {
                student.setDateOfBirth(dateOfBirth);
            }
        }
        
        System.out.print("Giới tính [" + student.getGender() + "] (Male/Female/Other): ");
        String gender = scanner.nextLine();
        if (!InputValidator.isEmpty(gender) && InputValidator.isValidGender(gender)) {
            student.setGender(gender);
        }
        
        System.out.print("Số điện thoại [" + student.getPhone() + "]: ");
        String phone = scanner.nextLine();
        if (!InputValidator.isEmpty(phone) && InputValidator.isValidPhone(phone)) {
            student.setPhone(phone);
        }
        
        System.out.print("Email [" + student.getEmail() + "]: ");
        String email = scanner.nextLine();
        if (!InputValidator.isEmpty(email) && InputValidator.isValidEmail(email)) {
            student.setEmail(email);
        }
        
        System.out.print("Địa chỉ [" + student.getAddress() + "]: ");
        String address = scanner.nextLine();
        if (!InputValidator.isEmpty(address)) {
            student.setAddress(address);
        }
        
        System.out.print("Mã khoa [" + student.getDepartmentId() + "]: ");
        String departmentId = scanner.nextLine();
        if (!InputValidator.isEmpty(departmentId)) {
            student.setDepartmentId(departmentId);
        }
        
        System.out.print("Trạng thái [" + student.getStatus() + "] (active/suspended/graduated/dropped): ");
        String status = scanner.nextLine();
        if (!InputValidator.isEmpty(status) && InputValidator.isValidStudentStatus(status)) {
            student.setStatus(status);
        }
        
        System.out.print("GPA [" + student.getGpa() + "] (0.0-4.0): ");
        String gpaStr = scanner.nextLine();
        if (!InputValidator.isEmpty(gpaStr)) {
            try {
                double gpa = Double.parseDouble(gpaStr);
                if (InputValidator.isValidGPA(gpa)) {
                    student.setGpa(gpa);
                }
            } catch (NumberFormatException e) {
                System.out.println("GPA không hợp lệ, giữ nguyên giá trị cũ.");
            }
        }
        
        if (studentRepository.updateStudent(student)) {
            System.out.println("Cập nhật thông tin sinh viên thành công!");
        } else {
            System.out.println("Lỗi khi cập nhật thông tin sinh viên!");
        }
    }

    /**
     * Xóa sinh viên
     */
    public void deleteStudent() {
        System.out.println("\n=== XÓA SINH VIÊN ===");
        
        String studentId = getValidInput("Nhập mã sinh viên cần xóa: ", InputValidator::isValidId);
        if (studentId == null) return;
        
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            System.out.println("Không tìm thấy sinh viên với mã " + studentId);
            return;
        }
        
        System.out.println("Thông tin sinh viên sẽ bị xóa:");
        System.out.println(student);
        
        System.out.print("Bạn có chắc chắn muốn xóa? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().equals("y") || confirm.toLowerCase().equals("yes")) {
            if (studentRepository.deleteStudent(studentId)) {
                System.out.println("Xóa sinh viên thành công!");
            } else {
                System.out.println("Lỗi khi xóa sinh viên!");
            }
        } else {
            System.out.println("Hủy thao tác xóa.");
        }
    }

    /**
     * Hiển thị thông tin sinh viên
     */
    public void viewStudent() {
        System.out.println("\n=== XEM THÔNG TIN SINH VIÊN ===");
        
        String studentId = getValidInput("Nhập mã sinh viên: ", InputValidator::isValidId);
        if (studentId == null) return;
        
        Student student = studentRepository.findById(studentId);
        if (student != null) {
            System.out.println("\nThông tin sinh viên:");
            System.out.println(student);
        } else {
            System.out.println("Không tìm thấy sinh viên với mã " + studentId);
        }
    }

    /**
     * Hiển thị danh sách tất cả sinh viên
     */
    public void listAllStudents() {
        System.out.println("\n=== DANH SÁCH TẤT CẢ SINH VIÊN ===");
        
        List<Student> students = studentRepository.findAll();
        if (students.isEmpty()) {
            System.out.println("Không có sinh viên nào trong hệ thống.");
        } else {
            System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-10s%n", 
                            "Mã SV", "Họ tên", "Ngày sinh", "Giới tính", "Điện thoại", "Email", "Trạng thái");
            System.out.println("-".repeat(120));
            
            for (Student student : students) {
                System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-10s%n",
                                student.getStudentId(),
                                student.getFullName(),
                                student.getDateOfBirth(),
                                student.getGender(),
                                student.getPhone(),
                                student.getEmail(),
                                student.getStatus());
            }
        }
    }

    /**
     * Tìm kiếm sinh viên theo tên
     */
    public void searchStudentsByName() {
        System.out.println("\n=== TÌM KIẾM SINH VIÊN THEO TÊN ===");
        
        System.out.print("Nhập tên sinh viên cần tìm: ");
        String name = scanner.nextLine();
        
        if (InputValidator.isEmpty(name)) {
            System.out.println("Tên không được để trống!");
            return;
        }
        
        List<Student> students = studentRepository.findByName(name);
        if (students.isEmpty()) {
            System.out.println("Không tìm thấy sinh viên nào với tên: " + name);
        } else {
            System.out.println("\nKết quả tìm kiếm:");
            System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s%n", 
                            "Mã SV", "Họ tên", "Ngày sinh", "Giới tính", "Điện thoại", "Email");
            System.out.println("-".repeat(110));
            
            for (Student student : students) {
                System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s%n",
                                student.getStudentId(),
                                student.getFullName(),
                                student.getDateOfBirth(),
                                student.getGender(),
                                student.getPhone(),
                                student.getEmail());
            }
        }
    }

    /**
     * Lấy input hợp lệ từ user
     */
    private String getValidInput(String prompt, java.util.function.Function<String, Boolean> validator) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            
            if (InputValidator.isEmpty(input)) {
                System.out.println("Dữ liệu không được để trống!");
                continue;
            }
            
            if (validator.apply(input)) {
                return input;
            } else {
                System.out.println("Dữ liệu không hợp lệ! Vui lòng nhập lại.");
            }
        }
    }

    /**
     * Lấy ngày hợp lệ từ user
     */
    private LocalDate getValidDateInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            
            if (InputValidator.isEmpty(input)) {
                System.out.println("Ngày không được để trống!");
                continue;
            }
            
            LocalDate date = InputValidator.parseDate(input);
            if (date != null) {
                return date;
            } else {
                System.out.println("Định dạng ngày không hợp lệ! Vui lòng nhập theo format dd/MM/yyyy.");
            }
        }
    }
}
