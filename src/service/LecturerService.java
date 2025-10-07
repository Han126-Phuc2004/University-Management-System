package service;

import entity.Lecturer;
import repository.LecturerRepository;
import util.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Service class cho Lecturer
 * Xử lý business logic liên quan đến giảng viên
 */
public class LecturerService {
    private LecturerRepository lecturerRepository;
    private Scanner scanner;

    public LecturerService() {
        this.lecturerRepository = new LecturerRepository();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Thêm giảng viên mới
     */
    public void addLecturer() {
        System.out.println("\n=== THÊM GIẢNG VIÊN MỚI ===");
        
        String lecturerId = getValidInput("Nhập mã giảng viên: ", InputValidator::isValidId);
        if (lecturerId == null) return;
        
        // Kiểm tra giảng viên đã tồn tại chưa
        if (lecturerRepository.findById(lecturerId) != null) {
            System.out.println("Giảng viên với mã " + lecturerId + " đã tồn tại!");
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
        
        System.out.print("Nhập bằng cấp: ");
        String degree = scanner.nextLine();
        
        System.out.print("Nhập chuyên ngành: ");
        String specialization = scanner.nextLine();
        
        LocalDate hireDate = LocalDate.now();
        
        System.out.print("Nhập trạng thái (active/on_leave/retired): ");
        String status = scanner.nextLine();
        if (!InputValidator.isValidLecturerStatus(status)) {
            status = "active";
        }
        
        Lecturer lecturer = new Lecturer(lecturerId, fullName, dateOfBirth, gender, phone, email, 
                                       address, departmentId, degree, specialization, hireDate, status);
        
        if (lecturerRepository.addLecturer(lecturer)) {
            System.out.println("Thêm giảng viên thành công!");
        } else {
            System.out.println("Lỗi khi thêm giảng viên!");
        }
    }

    /**
     * Cập nhật thông tin giảng viên
     */
    public void updateLecturer() {
        System.out.println("\n=== CẬP NHẬT THÔNG TIN GIẢNG VIÊN ===");
        
        String lecturerId = getValidInput("Nhập mã giảng viên cần cập nhật: ", InputValidator::isValidId);
        if (lecturerId == null) return;
        
        Lecturer lecturer = lecturerRepository.findById(lecturerId);
        if (lecturer == null) {
            System.out.println("Không tìm thấy giảng viên với mã " + lecturerId);
            return;
        }
        
        System.out.println("Thông tin hiện tại:");
        System.out.println(lecturer);
        
        System.out.println("\nNhập thông tin mới (Enter để giữ nguyên):");
        
        System.out.print("Họ tên [" + lecturer.getFullName() + "]: ");
        String fullName = scanner.nextLine();
        if (!InputValidator.isEmpty(fullName) && InputValidator.isValidName(fullName)) {
            lecturer.setFullName(fullName);
        }
        
        System.out.print("Ngày sinh [" + lecturer.getDateOfBirth() + "] (dd/MM/yyyy): ");
        String dateStr = scanner.nextLine();
        if (!InputValidator.isEmpty(dateStr)) {
            LocalDate dateOfBirth = InputValidator.parseDate(dateStr);
            if (dateOfBirth != null) {
                lecturer.setDateOfBirth(dateOfBirth);
            }
        }
        
        System.out.print("Giới tính [" + lecturer.getGender() + "] (Male/Female/Other): ");
        String gender = scanner.nextLine();
        if (!InputValidator.isEmpty(gender) && InputValidator.isValidGender(gender)) {
            lecturer.setGender(gender);
        }
        
        System.out.print("Số điện thoại [" + lecturer.getPhone() + "]: ");
        String phone = scanner.nextLine();
        if (!InputValidator.isEmpty(phone) && InputValidator.isValidPhone(phone)) {
            lecturer.setPhone(phone);
        }
        
        System.out.print("Email [" + lecturer.getEmail() + "]: ");
        String email = scanner.nextLine();
        if (!InputValidator.isEmpty(email) && InputValidator.isValidEmail(email)) {
            lecturer.setEmail(email);
        }
        
        System.out.print("Địa chỉ [" + lecturer.getAddress() + "]: ");
        String address = scanner.nextLine();
        if (!InputValidator.isEmpty(address)) {
            lecturer.setAddress(address);
        }
        
        System.out.print("Mã khoa [" + lecturer.getDepartmentId() + "]: ");
        String departmentId = scanner.nextLine();
        if (!InputValidator.isEmpty(departmentId)) {
            lecturer.setDepartmentId(departmentId);
        }
        
        System.out.print("Bằng cấp [" + lecturer.getDegree() + "]: ");
        String degree = scanner.nextLine();
        if (!InputValidator.isEmpty(degree)) {
            lecturer.setDegree(degree);
        }
        
        System.out.print("Chuyên ngành [" + lecturer.getSpecialization() + "]: ");
        String specialization = scanner.nextLine();
        if (!InputValidator.isEmpty(specialization)) {
            lecturer.setSpecialization(specialization);
        }
        
        System.out.print("Trạng thái [" + lecturer.getStatus() + "] (active/on_leave/retired): ");
        String status = scanner.nextLine();
        if (!InputValidator.isEmpty(status) && InputValidator.isValidLecturerStatus(status)) {
            lecturer.setStatus(status);
        }
        
        if (lecturerRepository.updateLecturer(lecturer)) {
            System.out.println("Cập nhật thông tin giảng viên thành công!");
        } else {
            System.out.println("Lỗi khi cập nhật thông tin giảng viên!");
        }
    }

    /**
     * Xóa giảng viên
     */
    public void deleteLecturer() {
        System.out.println("\n=== XÓA GIẢNG VIÊN ===");
        
        String lecturerId = getValidInput("Nhập mã giảng viên cần xóa: ", InputValidator::isValidId);
        if (lecturerId == null) return;
        
        Lecturer lecturer = lecturerRepository.findById(lecturerId);
        if (lecturer == null) {
            System.out.println("Không tìm thấy giảng viên với mã " + lecturerId);
            return;
        }
        
        System.out.println("Thông tin giảng viên sẽ bị xóa:");
        System.out.println(lecturer);
        
        System.out.print("Bạn có chắc chắn muốn xóa? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().equals("y") || confirm.toLowerCase().equals("yes")) {
            if (lecturerRepository.deleteLecturer(lecturerId)) {
                System.out.println("Xóa giảng viên thành công!");
            } else {
                System.out.println("Lỗi khi xóa giảng viên!");
            }
        } else {
            System.out.println("Hủy thao tác xóa.");
        }
    }

    /**
     * Hiển thị thông tin giảng viên
     */
    public void viewLecturer() {
        System.out.println("\n=== XEM THÔNG TIN GIẢNG VIÊN ===");
        
        String lecturerId = getValidInput("Nhập mã giảng viên: ", InputValidator::isValidId);
        if (lecturerId == null) return;
        
        Lecturer lecturer = lecturerRepository.findById(lecturerId);
        if (lecturer != null) {
            System.out.println("\nThông tin giảng viên:");
            System.out.println(lecturer);
        } else {
            System.out.println("Không tìm thấy giảng viên với mã " + lecturerId);
        }
    }

    /**
     * Hiển thị danh sách tất cả giảng viên
     */
    public void listAllLecturers() {
        System.out.println("\n=== DANH SÁCH TẤT CẢ GIẢNG VIÊN ===");
        
        List<Lecturer> lecturers = lecturerRepository.findAll();
        if (lecturers.isEmpty()) {
            System.out.println("Không có giảng viên nào trong hệ thống.");
        } else {
            System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-20s %-10s%n", 
                            "Mã GV", "Họ tên", "Ngày sinh", "Giới tính", "Điện thoại", "Email", "Bằng cấp", "Trạng thái");
            System.out.println("-".repeat(140));
            
            for (Lecturer lecturer : lecturers) {
                System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-20s %-10s%n",
                                lecturer.getLecturerId(),
                                lecturer.getFullName(),
                                lecturer.getDateOfBirth(),
                                lecturer.getGender(),
                                lecturer.getPhone(),
                                lecturer.getEmail(),
                                lecturer.getDegree(),
                                lecturer.getStatus());
            }
        }
    }

    /**
     * Tìm kiếm giảng viên theo tên
     */
    public void searchLecturersByName() {
        System.out.println("\n=== TÌM KIẾM GIẢNG VIÊN THEO TÊN ===");
        
        System.out.print("Nhập tên giảng viên cần tìm: ");
        String name = scanner.nextLine();
        
        if (InputValidator.isEmpty(name)) {
            System.out.println("Tên không được để trống!");
            return;
        }
        
        List<Lecturer> lecturers = lecturerRepository.findByName(name);
        if (lecturers.isEmpty()) {
            System.out.println("Không tìm thấy giảng viên nào với tên: " + name);
        } else {
            System.out.println("\nKết quả tìm kiếm:");
            System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-20s%n", 
                            "Mã GV", "Họ tên", "Ngày sinh", "Giới tính", "Điện thoại", "Email", "Bằng cấp");
            System.out.println("-".repeat(130));
            
            for (Lecturer lecturer : lecturers) {
                System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-20s%n",
                                lecturer.getLecturerId(),
                                lecturer.getFullName(),
                                lecturer.getDateOfBirth(),
                                lecturer.getGender(),
                                lecturer.getPhone(),
                                lecturer.getEmail(),
                                lecturer.getDegree());
            }
        }
    }

    /**
     * Tìm kiếm giảng viên theo khoa
     */
    public void searchLecturersByDepartment() {
        System.out.println("\n=== TÌM KIẾM GIẢNG VIÊN THEO KHOA ===");
        
        System.out.print("Nhập mã khoa: ");
        String departmentId = scanner.nextLine();
        
        if (InputValidator.isEmpty(departmentId)) {
            System.out.println("Mã khoa không được để trống!");
            return;
        }
        
        List<Lecturer> lecturers = lecturerRepository.findByDepartment(departmentId);
        if (lecturers.isEmpty()) {
            System.out.println("Không tìm thấy giảng viên nào trong khoa " + departmentId);
        } else {
            System.out.println("\nDanh sách giảng viên trong khoa " + departmentId + ":");
            System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-20s%n", 
                            "Mã GV", "Họ tên", "Ngày sinh", "Giới tính", "Điện thoại", "Email", "Bằng cấp");
            System.out.println("-".repeat(130));
            
            for (Lecturer lecturer : lecturers) {
                System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-20s%n",
                                lecturer.getLecturerId(),
                                lecturer.getFullName(),
                                lecturer.getDateOfBirth(),
                                lecturer.getGender(),
                                lecturer.getPhone(),
                                lecturer.getEmail(),
                                lecturer.getDegree());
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
