package controller;

import repository.StudentRepository;
import repository.LecturerRepository;
import repository.CourseRepository;
import repository.EnrollmentRepository;
import entity.Student;
import entity.Lecturer;
import entity.Course;
import entity.Enrollment;

import java.util.List;
import java.util.Scanner;

/**
 * Controller class để xử lý các báo cáo và thống kê
 * Cung cấp các chức năng báo cáo đơn giản
 */
public class ReportController {
    private StudentRepository studentRepository;
    private LecturerRepository lecturerRepository;
    private CourseRepository courseRepository;
    private EnrollmentRepository enrollmentRepository;
    private Scanner scanner;

    public ReportController() {
        this.studentRepository = new StudentRepository();
        this.lecturerRepository = new LecturerRepository();
        this.courseRepository = new CourseRepository();
        this.enrollmentRepository = new EnrollmentRepository();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Hiển thị menu báo cáo
     */
    public void showReportMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("      BÁO CÁO VÀ THỐNG KÊ");
            System.out.println("=".repeat(40));
            System.out.println("1. Thống kê tổng quan");
            System.out.println("2. Báo cáo sinh viên theo khoa");
            System.out.println("3. Báo cáo khóa học theo giảng viên");
            System.out.println("4. Báo cáo đăng ký môn học");
            System.out.println("5. Báo cáo điểm số");
            System.out.println("6. Báo cáo sinh viên có GPA cao nhất");
            System.out.println("7. Báo cáo khóa học đông sinh viên nhất");
            System.out.println("0. Quay lại menu chính");
            System.out.println("=".repeat(40));
            System.out.print("Vui lòng chọn chức năng (0-7): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        showGeneralStatistics();
                        break;
                    case 2:
                        showStudentsByDepartment();
                        break;
                    case 3:
                        showCoursesByLecturer();
                        break;
                    case 4:
                        showEnrollmentReport();
                        break;
                    case 5:
                        showScoreReport();
                        break;
                    case 6:
                        showTopGPAStudents();
                        break;
                    case 7:
                        showMostPopularCourses();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 0-7.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    /**
     * Hiển thị thống kê tổng quan
     */
    private void showGeneralStatistics() {
        System.out.println("\n=== THỐNG KÊ TỔNG QUAN ===");
        
        List<Student> students = studentRepository.findAll();
        List<Lecturer> lecturers = lecturerRepository.findAll();
        List<Course> courses = courseRepository.findAll();
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        
        System.out.println("Tổng số sinh viên: " + students.size());
        System.out.println("Tổng số giảng viên: " + lecturers.size());
        System.out.println("Tổng số khóa học: " + courses.size());
        System.out.println("Tổng số đăng ký: " + enrollments.size());
        
        // Thống kê sinh viên theo trạng thái
        long activeStudents = students.stream()
                .filter(s -> "active".equalsIgnoreCase(s.getStatus()))
                .count();
        long graduatedStudents = students.stream()
                .filter(s -> "graduated".equalsIgnoreCase(s.getStatus()))
                .count();
        long suspendedStudents = students.stream()
                .filter(s -> "suspended".equalsIgnoreCase(s.getStatus()))
                .count();
        
        System.out.println("\nThống kê sinh viên theo trạng thái:");
        System.out.println("- Sinh viên đang học: " + activeStudents);
        System.out.println("- Sinh viên đã tốt nghiệp: " + graduatedStudents);
        System.out.println("- Sinh viên bị đình chỉ: " + suspendedStudents);
        
        // Thống kê khóa học theo trạng thái
        long openCourses = courses.stream()
                .filter(c -> "open".equalsIgnoreCase(c.getStatus()))
                .count();
        long closedCourses = courses.stream()
                .filter(c -> "closed".equalsIgnoreCase(c.getStatus()))
                .count();
        long cancelledCourses = courses.stream()
                .filter(c -> "cancelled".equalsIgnoreCase(c.getStatus()))
                .count();
        
        System.out.println("\nThống kê khóa học theo trạng thái:");
        System.out.println("- Khóa học đang mở: " + openCourses);
        System.out.println("- Khóa học đã đóng: " + closedCourses);
        System.out.println("- Khóa học bị hủy: " + cancelledCourses);
        
        // Thống kê đăng ký theo trạng thái
        long enrolledCount = enrollments.stream()
                .filter(e -> "enrolled".equalsIgnoreCase(e.getStatus()))
                .count();
        long completedCount = enrollments.stream()
                .filter(e -> "completed".equalsIgnoreCase(e.getStatus()))
                .count();
        long droppedCount = enrollments.stream()
                .filter(e -> "dropped".equalsIgnoreCase(e.getStatus()))
                .count();
        
        System.out.println("\nThống kê đăng ký theo trạng thái:");
        System.out.println("- Đang học: " + enrolledCount);
        System.out.println("- Đã hoàn thành: " + completedCount);
        System.out.println("- Đã hủy: " + droppedCount);
    }

    /**
     * Báo cáo sinh viên theo khoa
     */
    private void showStudentsByDepartment() {
        System.out.println("\n=== BÁO CÁO SINH VIÊN THEO KHOA ===");
        
        System.out.print("Nhập mã khoa: ");
        String departmentId = scanner.nextLine();
        
        if (departmentId.trim().isEmpty()) {
            System.out.println("Mã khoa không được để trống!");
            return;
        }
        
        List<Student> students = studentRepository.findByDepartment(departmentId);
        
        if (students.isEmpty()) {
            System.out.println("Không có sinh viên nào trong khoa " + departmentId);
        } else {
            System.out.println("\nDanh sách sinh viên trong khoa " + departmentId + ":");
            System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-10s %-8s%n", 
                            "Mã SV", "Họ tên", "Ngày sinh", "Giới tính", "Điện thoại", "Email", "Trạng thái", "GPA");
            System.out.println("-".repeat(130));
            
            for (Student student : students) {
                System.out.printf("%-15s %-30s %-12s %-8s %-15s %-30s %-10s %-8.2f%n",
                                student.getStudentId(),
                                student.getFullName(),
                                student.getDateOfBirth(),
                                student.getGender(),
                                student.getPhone(),
                                student.getEmail(),
                                student.getStatus(),
                                student.getGpa());
            }
            
            System.out.println("\nTổng số sinh viên trong khoa: " + students.size());
        }
    }

    /**
     * Báo cáo khóa học theo giảng viên
     */
    private void showCoursesByLecturer() {
        System.out.println("\n=== BÁO CÁO KHÓA HỌC THEO GIẢNG VIÊN ===");
        
        System.out.print("Nhập mã giảng viên: ");
        String lecturerId = scanner.nextLine();
        
        if (lecturerId.trim().isEmpty()) {
            System.out.println("Mã giảng viên không được để trống!");
            return;
        }
        
        List<Course> courses = courseRepository.findByLecturer(lecturerId);
        
        if (courses.isEmpty()) {
            System.out.println("Không có khóa học nào của giảng viên " + lecturerId);
        } else {
            System.out.println("\nDanh sách khóa học của giảng viên " + lecturerId + ":");
            System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s %-10s%n", 
                            "Mã KH", "Tên khóa học", "Tín chỉ", "Khoa", "Học kỳ", "Phòng", "Tối đa", "Đã đăng ký", "Trạng thái");
            System.out.println("-".repeat(130));
            
            for (Course course : courses) {
                System.out.printf("%-15s %-30s %-8s %-15s %-15s %-15s %-10s %-10s %-10s%n",
                                course.getCourseId(),
                                course.getCourseName(),
                                course.getCredits(),
                                course.getDepartmentId(),
                                course.getSemesterId(),
                                course.getRoom(),
                                course.getMaxStudents(),
                                course.getEnrolledStudents(),
                                course.getStatus());
            }
            
            System.out.println("\nTổng số khóa học: " + courses.size());
        }
    }

    /**
     * Báo cáo đăng ký môn học
     */
    private void showEnrollmentReport() {
        System.out.println("\n=== BÁO CÁO ĐĂNG KÝ MÔN HỌC ===");
        
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        
        if (enrollments.isEmpty()) {
            System.out.println("Không có đăng ký nào trong hệ thống!");
        } else {
            System.out.println("Tổng số đăng ký: " + enrollments.size());
            
            // Thống kê theo trạng thái
            long enrolledCount = enrollments.stream()
                    .filter(e -> "enrolled".equalsIgnoreCase(e.getStatus()))
                    .count();
            long completedCount = enrollments.stream()
                    .filter(e -> "completed".equalsIgnoreCase(e.getStatus()))
                    .count();
            long droppedCount = enrollments.stream()
                    .filter(e -> "dropped".equalsIgnoreCase(e.getStatus()))
                    .count();
            long failedCount = enrollments.stream()
                    .filter(e -> "failed".equalsIgnoreCase(e.getStatus()))
                    .count();
            
            System.out.println("\nThống kê theo trạng thái:");
            System.out.println("- Đang học: " + enrolledCount);
            System.out.println("- Đã hoàn thành: " + completedCount);
            System.out.println("- Đã hủy: " + droppedCount);
            System.out.println("- Trượt: " + failedCount);
            
            // Hiển thị danh sách đăng ký
            System.out.println("\nDanh sách đăng ký:");
            System.out.printf("%-15s %-15s %-15s %-20s %-10s%n", 
                            "Mã đăng ký", "Mã sinh viên", "Mã khóa học", "Ngày đăng ký", "Trạng thái");
            System.out.println("-".repeat(80));
            
            for (Enrollment enrollment : enrollments) {
                System.out.printf("%-15s %-15s %-15s %-20s %-10s%n",
                                enrollment.getEnrollmentId(),
                                enrollment.getStudentId(),
                                enrollment.getCourseId(),
                                enrollment.getEnrollmentDate(),
                                enrollment.getStatus());
            }
        }
    }

    /**
     * Báo cáo điểm số
     */
    private void showScoreReport() {
        System.out.println("\n=== BÁO CÁO ĐIỂM SỐ ===");
        
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        
        // Lọc các đăng ký có điểm số
        List<Enrollment> scoredEnrollments = enrollments.stream()
                .filter(e -> e.getTotalScore() != null)
                .toList();
        
        if (scoredEnrollments.isEmpty()) {
            System.out.println("Không có điểm số nào trong hệ thống!");
        } else {
            System.out.println("Tổng số đăng ký có điểm: " + scoredEnrollments.size());
            
            // Thống kê điểm theo mức
            long excellentCount = scoredEnrollments.stream()
                    .filter(e -> e.getTotalScore() >= 8.5)
                    .count();
            long goodCount = scoredEnrollments.stream()
                    .filter(e -> e.getTotalScore() >= 7.0 && e.getTotalScore() < 8.5)
                    .count();
            long averageCount = scoredEnrollments.stream()
                    .filter(e -> e.getTotalScore() >= 5.5 && e.getTotalScore() < 7.0)
                    .count();
            long poorCount = scoredEnrollments.stream()
                    .filter(e -> e.getTotalScore() < 5.5)
                    .count();
            
            System.out.println("\nThống kê điểm theo mức:");
            System.out.println("- Xuất sắc (>= 8.5): " + excellentCount);
            System.out.println("- Giỏi (7.0 - 8.4): " + goodCount);
            System.out.println("- Trung bình (5.5 - 6.9): " + averageCount);
            System.out.println("- Yếu (< 5.5): " + poorCount);
            
            // Hiển thị danh sách điểm
            System.out.println("\nDanh sách điểm số:");
            System.out.printf("%-15s %-15s %-15s %-10s %-10s %-10s %-5s%n", 
                            "Mã đăng ký", "Mã sinh viên", "Mã khóa học", "Giữa kỳ", "Cuối kỳ", "Tổng kết", "Điểm");
            System.out.println("-".repeat(90));
            
            for (Enrollment enrollment : scoredEnrollments) {
                System.out.printf("%-15s %-15s %-15s %-10.2f %-10.2f %-10.2f %-5s%n",
                                enrollment.getEnrollmentId(),
                                enrollment.getStudentId(),
                                enrollment.getCourseId(),
                                enrollment.getMidtermScore(),
                                enrollment.getFinalScore(),
                                enrollment.getTotalScore(),
                                enrollment.getGrade());
            }
        }
    }

    /**
     * Báo cáo sinh viên có GPA cao nhất
     */
    private void showTopGPAStudents() {
        System.out.println("\n=== BÁO CÁO SINH VIÊN CÓ GPA CAO NHẤT ===");
        
        List<Student> students = studentRepository.findAll();
        
        if (students.isEmpty()) {
            System.out.println("Không có sinh viên nào trong hệ thống!");
        } else {
            // Sắp xếp theo GPA giảm dần
            List<Student> sortedStudents = students.stream()
                    .filter(s -> s.getGpa() > 0)
                    .sorted((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()))
                    .toList();
            
            if (sortedStudents.isEmpty()) {
                System.out.println("Không có sinh viên nào có GPA!");
            } else {
                System.out.println("Top 10 sinh viên có GPA cao nhất:");
                System.out.printf("%-15s %-30s %-15s %-8s%n", 
                                "Mã SV", "Họ tên", "Khoa", "GPA");
                System.out.println("-".repeat(70));
                
                int count = Math.min(10, sortedStudents.size());
                for (int i = 0; i < count; i++) {
                    Student student = sortedStudents.get(i);
                    System.out.printf("%-15s %-30s %-15s %-8.2f%n",
                                    student.getStudentId(),
                                    student.getFullName(),
                                    student.getDepartmentId(),
                                    student.getGpa());
                }
            }
        }
    }

    /**
     * Báo cáo khóa học đông sinh viên nhất
     */
    private void showMostPopularCourses() {
        System.out.println("\n=== BÁO CÁO KHÓA HỌC ĐÔNG SINH VIÊN NHẤT ===");
        
        List<Course> courses = courseRepository.findAll();
        
        if (courses.isEmpty()) {
            System.out.println("Không có khóa học nào trong hệ thống!");
        } else {
            // Sắp xếp theo số lượng sinh viên đăng ký giảm dần
            List<Course> sortedCourses = courses.stream()
                    .sorted((c1, c2) -> Integer.compare(c2.getEnrolledStudents(), c1.getEnrolledStudents()))
                    .toList();
            
            System.out.println("Top 10 khóa học đông sinh viên nhất:");
            System.out.printf("%-15s %-30s %-15s %-10s %-10s%n", 
                            "Mã KH", "Tên khóa học", "Giảng viên", "Tối đa", "Đã đăng ký");
            System.out.println("-".repeat(90));
            
            int count = Math.min(10, sortedCourses.size());
            for (int i = 0; i < count; i++) {
                Course course = sortedCourses.get(i);
                System.out.printf("%-15s %-30s %-15s %-10s %-10s%n",
                                course.getCourseId(),
                                course.getCourseName(),
                                course.getLecturerId(),
                                course.getMaxStudents(),
                                course.getEnrolledStudents());
            }
        }
    }
}
