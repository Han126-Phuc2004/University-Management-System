package service;

import entity.Course;
import repository.CourseRepository;
import util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Service class cho Course
 * Xử lý business logic liên quan đến khóa học
 */
public class CourseService {
    private CourseRepository courseRepository;
    private Scanner scanner;

    public CourseService() {
        this.courseRepository = new CourseRepository();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Thêm khóa học mới
     */
    public void addCourse() {
        System.out.println("\n=== THÊM KHÓA HỌC MỚI ===");
        
        String courseId = getValidInput("Nhập mã khóa học: ", InputValidator::isValidId);
        if (courseId == null) return;
        
        // Kiểm tra khóa học đã tồn tại chưa
        if (courseRepository.findById(courseId) != null) {
            System.out.println("Khóa học với mã " + courseId + " đã tồn tại!");
            return;
        }
        
        System.out.print("Nhập tên khóa học: ");
        String courseName = scanner.nextLine();
        if (InputValidator.isEmpty(courseName)) {
            System.out.println("Tên khóa học không được để trống!");
            return;
        }
        
        System.out.print("Nhập mô tả khóa học: ");
        String description = scanner.nextLine();
        
        int credits = getValidCreditsInput("Nhập số tín chỉ (1-6): ");
        if (credits == -1) return;
        
        System.out.print("Nhập mã giảng viên: ");
        String lecturerId = scanner.nextLine();
        
        System.out.print("Nhập mã khoa: ");
        String departmentId = scanner.nextLine();
        
        System.out.print("Nhập mã học kỳ: ");
        String semesterId = scanner.nextLine();
        
        int maxStudents = getValidMaxStudentsInput("Nhập số lượng sinh viên tối đa: ");
        if (maxStudents == -1) return;
        
        System.out.print("Nhập phòng học: ");
        String room = scanner.nextLine();
        
        System.out.print("Nhập lịch học: ");
        String schedule = scanner.nextLine();
        
        System.out.print("Nhập trạng thái (open/closed/cancelled): ");
        String status = scanner.nextLine();
        if (!InputValidator.isValidCourseStatus(status)) {
            status = "open";
        }
        
        Course course = new Course(courseId, courseName, description, credits, lecturerId, 
                                  departmentId, semesterId, maxStudents, 0, room, schedule, status);
        
        if (courseRepository.addCourse(course)) {
            System.out.println("Thêm khóa học thành công!");
        } else {
            System.out.println("Lỗi khi thêm khóa học!");
        }
    }

    /**
     * Cập nhật thông tin khóa học
     */
    public void updateCourse() {
        System.out.println("\n=== CẬP NHẬT THÔNG TIN KHÓA HỌC ===");
        
        String courseId = getValidInput("Nhập mã khóa học cần cập nhật: ", InputValidator::isValidId);
        if (courseId == null) return;
        
        Course course = courseRepository.findById(courseId);
        if (course == null) {
            System.out.println("Không tìm thấy khóa học với mã " + courseId);
            return;
        }
        
        System.out.println("Thông tin hiện tại:");
        System.out.println(course);
        
        System.out.println("\nNhập thông tin mới (Enter để giữ nguyên):");
        
        System.out.print("Tên khóa học [" + course.getCourseName() + "]: ");
        String courseName = scanner.nextLine();
        if (!InputValidator.isEmpty(courseName)) {
            course.setCourseName(courseName);
        }
        
        System.out.print("Mô tả [" + course.getDescription() + "]: ");
        String description = scanner.nextLine();
        if (!InputValidator.isEmpty(description)) {
            course.setDescription(description);
        }
        
        System.out.print("Số tín chỉ [" + course.getCredits() + "] (1-6): ");
        String creditsStr = scanner.nextLine();
        if (!InputValidator.isEmpty(creditsStr)) {
            try {
                int credits = Integer.parseInt(creditsStr);
                if (InputValidator.isValidCredits(credits)) {
                    course.setCredits(credits);
                }
            } catch (NumberFormatException e) {
                System.out.println("Số tín chỉ không hợp lệ, giữ nguyên giá trị cũ.");
            }
        }
        
        System.out.print("Mã giảng viên [" + course.getLecturerId() + "]: ");
        String lecturerId = scanner.nextLine();
        if (!InputValidator.isEmpty(lecturerId)) {
            course.setLecturerId(lecturerId);
        }
        
        System.out.print("Mã khoa [" + course.getDepartmentId() + "]: ");
        String departmentId = scanner.nextLine();
        if (!InputValidator.isEmpty(departmentId)) {
            course.setDepartmentId(departmentId);
        }
        
        System.out.print("Mã học kỳ [" + course.getSemesterId() + "]: ");
        String semesterId = scanner.nextLine();
        if (!InputValidator.isEmpty(semesterId)) {
            course.setSemesterId(semesterId);
        }
        
        System.out.print("Số lượng sinh viên tối đa [" + course.getMaxStudents() + "]: ");
        String maxStudentsStr = scanner.nextLine();
        if (!InputValidator.isEmpty(maxStudentsStr)) {
            try {
                int maxStudents = Integer.parseInt(maxStudentsStr);
                if (InputValidator.isValidMaxStudents(maxStudents)) {
                    course.setMaxStudents(maxStudents);
                }
            } catch (NumberFormatException e) {
                System.out.println("Số lượng sinh viên tối đa không hợp lệ, giữ nguyên giá trị cũ.");
            }
        }
        
        System.out.print("Phòng học [" + course.getRoom() + "]: ");
        String room = scanner.nextLine();
        if (!InputValidator.isEmpty(room)) {
            course.setRoom(room);
        }
        
        System.out.print("Lịch học [" + course.getSchedule() + "]: ");
        String schedule = scanner.nextLine();
        if (!InputValidator.isEmpty(schedule)) {
            course.setSchedule(schedule);
        }
        
        System.out.print("Trạng thái [" + course.getStatus() + "] (open/closed/cancelled): ");
        String status = scanner.nextLine();
        if (!InputValidator.isEmpty(status) && InputValidator.isValidCourseStatus(status)) {
            course.setStatus(status);
        }
        
        if (courseRepository.updateCourse(course)) {
            System.out.println("Cập nhật thông tin khóa học thành công!");
        } else {
            System.out.println("Lỗi khi cập nhật thông tin khóa học!");
        }
    }

    /**
     * Xóa khóa học
     */
    public void deleteCourse() {
        System.out.println("\n=== XÓA KHÓA HỌC ===");
        
        String courseId = getValidInput("Nhập mã khóa học cần xóa: ", InputValidator::isValidId);
        if (courseId == null) return;
        
        Course course = courseRepository.findById(courseId);
        if (course == null) {
            System.out.println("Không tìm thấy khóa học với mã " + courseId);
            return;
        }
        
        System.out.println("Thông tin khóa học sẽ bị xóa:");
        System.out.println(course);
        
        System.out.print("Bạn có chắc chắn muốn xóa? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().equals("y") || confirm.toLowerCase().equals("yes")) {
            if (courseRepository.deleteCourse(courseId)) {
                System.out.println("Xóa khóa học thành công!");
            } else {
                System.out.println("Lỗi khi xóa khóa học!");
            }
        } else {
            System.out.println("Hủy thao tác xóa.");
        }
    }

    /**
     * Hiển thị thông tin khóa học
     */
    public void viewCourse() {
        System.out.println("\n=== XEM THÔNG TIN KHÓA HỌC ===");
        
        String courseId = getValidInput("Nhập mã khóa học: ", InputValidator::isValidId);
        if (courseId == null) return;
        
        Course course = courseRepository.findById(courseId);
        if (course != null) {
            System.out.println("\nThông tin khóa học:");
            System.out.println(course);
        } else {
            System.out.println("Không tìm thấy khóa học với mã " + courseId);
        }
    }

    /**
     * Hiển thị danh sách tất cả khóa học
     */
    public void listAllCourses() {
        System.out.println("\n=== DANH SÁCH TẤT CẢ KHÓA HỌC ===");
        
        List<Course> courses = courseRepository.findAll();
        if (courses.isEmpty()) {
            System.out.println("Không có khóa học nào trong hệ thống.");
        } else {
            System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s %-10s%n", 
                            "Mã KH", "Tên khóa học", "Tín chỉ", "Giảng viên", "Khoa", "Học kỳ", "Tối đa", "Đã đăng ký", "Trạng thái");
            System.out.println("-".repeat(130));
            
            for (Course course : courses) {
                System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s %-10s%n",
                                course.getCourseId(),
                                course.getCourseName(),
                                course.getCredits(),
                                course.getLecturerId(),
                                course.getDepartmentId(),
                                course.getSemesterId(),
                                course.getMaxStudents(),
                                course.getEnrolledStudents(),
                                course.getStatus());
            }
        }
    }

    /**
     * Tìm kiếm khóa học theo tên
     */
    public void searchCoursesByName() {
        System.out.println("\n=== TÌM KIẾM KHÓA HỌC THEO TÊN ===");
        
        System.out.print("Nhập tên khóa học cần tìm: ");
        String name = scanner.nextLine();
        
        if (InputValidator.isEmpty(name)) {
            System.out.println("Tên không được để trống!");
            return;
        }
        
        List<Course> courses = courseRepository.findByName(name);
        if (courses.isEmpty()) {
            System.out.println("Không tìm thấy khóa học nào với tên: " + name);
        } else {
            System.out.println("\nKết quả tìm kiếm:");
            System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s%n", 
                            "Mã KH", "Tên khóa học", "Tín chỉ", "Giảng viên", "Khoa", "Học kỳ", "Tối đa", "Đã đăng ký");
            System.out.println("-".repeat(120));
            
            for (Course course : courses) {
                System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s%n",
                                course.getCourseId(),
                                course.getCourseName(),
                                course.getCredits(),
                                course.getLecturerId(),
                                course.getDepartmentId(),
                                course.getSemesterId(),
                                course.getMaxStudents(),
                                course.getEnrolledStudents());
            }
        }
    }

    /**
     * Tìm kiếm khóa học theo giảng viên
     */
    public void searchCoursesByLecturer() {
        System.out.println("\n=== TÌM KIẾM KHÓA HỌC THEO GIẢNG VIÊN ===");
        
        System.out.print("Nhập mã giảng viên: ");
        String lecturerId = scanner.nextLine();
        
        if (InputValidator.isEmpty(lecturerId)) {
            System.out.println("Mã giảng viên không được để trống!");
            return;
        }
        
        List<Course> courses = courseRepository.findByLecturer(lecturerId);
        if (courses.isEmpty()) {
            System.out.println("Không tìm thấy khóa học nào của giảng viên " + lecturerId);
        } else {
            System.out.println("\nDanh sách khóa học của giảng viên " + lecturerId + ":");
            System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s%n", 
                            "Mã KH", "Tên khóa học", "Tín chỉ", "Khoa", "Học kỳ", "Phòng", "Tối đa", "Đã đăng ký");
            System.out.println("-".repeat(120));
            
            for (Course course : courses) {
                System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s%n",
                                course.getCourseId(),
                                course.getCourseName(),
                                course.getCredits(),
                                course.getDepartmentId(),
                                course.getSemesterId(),
                                course.getRoom(),
                                course.getMaxStudents(),
                                course.getEnrolledStudents());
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
     * Lấy số tín chỉ hợp lệ từ user
     */
    private int getValidCreditsInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            
            if (InputValidator.isEmpty(input)) {
                System.out.println("Số tín chỉ không được để trống!");
                continue;
            }
            
            try {
                int credits = Integer.parseInt(input);
                if (InputValidator.isValidCredits(credits)) {
                    return credits;
                } else {
                    System.out.println("Số tín chỉ phải từ 1 đến 6!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Số tín chỉ phải là số nguyên!");
            }
        }
    }

    /**
     * Lấy số lượng sinh viên tối đa hợp lệ từ user
     */
    private int getValidMaxStudentsInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            
            if (InputValidator.isEmpty(input)) {
                System.out.println("Số lượng sinh viên tối đa không được để trống!");
                continue;
            }
            
            try {
                int maxStudents = Integer.parseInt(input);
                if (InputValidator.isValidMaxStudents(maxStudents)) {
                    return maxStudents;
                } else {
                    System.out.println("Số lượng sinh viên tối đa phải lớn hơn 0!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Số lượng sinh viên tối đa phải là số nguyên!");
            }
        }
    }
}
