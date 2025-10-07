package repository;

import entity.Student;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class cho Student entity
 * Xử lý các thao tác CRUD với database
 */
public class StudentRepository {
    private Connection connection;

    public StudentRepository() {
        this.connection = DBConnection.getConnection();
    }

    /**
     * Thêm sinh viên mới
     */
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO student (student_id, full_name, date_of_birth, gender, phone, email, " +
                     "address, department_id, enrollment_date, status, gpa) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, student.getStudentId());
            stmt.setString(2, student.getFullName());
            stmt.setDate(3, Date.valueOf(student.getDateOfBirth()));
            stmt.setString(4, student.getGender());
            stmt.setString(5, student.getPhone());
            stmt.setString(6, student.getEmail());
            stmt.setString(7, student.getAddress());
            stmt.setString(8, student.getDepartmentId());
            stmt.setDate(9, Date.valueOf(student.getEnrollmentDate()));
            stmt.setString(10, student.getStatus());
            stmt.setDouble(11, student.getGpa());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm sinh viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật thông tin sinh viên
     */
    public boolean updateStudent(Student student) {
        String sql = "UPDATE student SET full_name=?, date_of_birth=?, gender=?, phone=?, email=?, " +
                     "address=?, department_id=?, enrollment_date=?, status=?, gpa=?, updated_at=CURRENT_TIMESTAMP " +
                     "WHERE student_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, student.getFullName());
            stmt.setDate(2, Date.valueOf(student.getDateOfBirth()));
            stmt.setString(3, student.getGender());
            stmt.setString(4, student.getPhone());
            stmt.setString(5, student.getEmail());
            stmt.setString(6, student.getAddress());
            stmt.setString(7, student.getDepartmentId());
            stmt.setDate(8, Date.valueOf(student.getEnrollmentDate()));
            stmt.setString(9, student.getStatus());
            stmt.setDouble(10, student.getGpa());
            stmt.setString(11, student.getStudentId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật sinh viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa sinh viên
     */
    public boolean deleteStudent(String studentId) {
        String sql = "DELETE FROM student WHERE student_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, studentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa sinh viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tìm sinh viên theo ID
     */
    public Student findById(String studentId) {
        String sql = "SELECT * FROM student WHERE student_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm sinh viên: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lấy danh sách tất cả sinh viên
     */
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student ORDER BY student_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách sinh viên: " + e.getMessage());
        }
        return students;
    }

    /**
     * Tìm sinh viên theo tên
     */
    public List<Student> findByName(String name) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE full_name LIKE ? ORDER BY student_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm sinh viên theo tên: " + e.getMessage());
        }
        return students;
    }

    /**
     * Tìm sinh viên theo khoa
     */
    public List<Student> findByDepartment(String departmentId) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE department_id=? ORDER BY student_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, departmentId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm sinh viên theo khoa: " + e.getMessage());
        }
        return students;
    }

    /**
     * Chuyển đổi ResultSet thành Student object
     */
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setStudentId(rs.getString("student_id"));
        student.setFullName(rs.getString("full_name"));
        student.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        student.setGender(rs.getString("gender"));
        student.setPhone(rs.getString("phone"));
        student.setEmail(rs.getString("email"));
        student.setAddress(rs.getString("address"));
        student.setDepartmentId(rs.getString("department_id"));
        student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
        student.setStatus(rs.getString("status"));
        student.setGpa(rs.getDouble("gpa"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            student.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            student.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return student;
    }
}
