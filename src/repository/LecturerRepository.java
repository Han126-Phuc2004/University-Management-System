package repository;

import entity.Lecturer;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class cho Lecturer entity
 * Xử lý các thao tác CRUD với database
 */
public class LecturerRepository {
    private Connection connection;

    public LecturerRepository() {
        this.connection = DBConnection.getConnection();
    }

    /**
     * Thêm giảng viên mới
     */
    public boolean addLecturer(Lecturer lecturer) {
        String sql = "INSERT INTO lecturer (lecturer_id, full_name, date_of_birth, gender, phone, email, " +
                     "address, department_id, degree, specialization, hire_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, lecturer.getLecturerId());
            stmt.setString(2, lecturer.getFullName());
            stmt.setDate(3, Date.valueOf(lecturer.getDateOfBirth()));
            stmt.setString(4, lecturer.getGender());
            stmt.setString(5, lecturer.getPhone());
            stmt.setString(6, lecturer.getEmail());
            stmt.setString(7, lecturer.getAddress());
            stmt.setString(8, lecturer.getDepartmentId());
            stmt.setString(9, lecturer.getDegree());
            stmt.setString(10, lecturer.getSpecialization());
            stmt.setDate(11, Date.valueOf(lecturer.getHireDate()));
            stmt.setString(12, lecturer.getStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm giảng viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật thông tin giảng viên
     */
    public boolean updateLecturer(Lecturer lecturer) {
        String sql = "UPDATE lecturer SET full_name=?, date_of_birth=?, gender=?, phone=?, email=?, " +
                     "address=?, department_id=?, degree=?, specialization=?, hire_date=?, status=?, updated_at=CURRENT_TIMESTAMP " +
                     "WHERE lecturer_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, lecturer.getFullName());
            stmt.setDate(2, Date.valueOf(lecturer.getDateOfBirth()));
            stmt.setString(3, lecturer.getGender());
            stmt.setString(4, lecturer.getPhone());
            stmt.setString(5, lecturer.getEmail());
            stmt.setString(6, lecturer.getAddress());
            stmt.setString(7, lecturer.getDepartmentId());
            stmt.setString(8, lecturer.getDegree());
            stmt.setString(9, lecturer.getSpecialization());
            stmt.setDate(10, Date.valueOf(lecturer.getHireDate()));
            stmt.setString(11, lecturer.getStatus());
            stmt.setString(12, lecturer.getLecturerId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật giảng viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa giảng viên
     */
    public boolean deleteLecturer(String lecturerId) {
        String sql = "DELETE FROM lecturer WHERE lecturer_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, lecturerId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa giảng viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tìm giảng viên theo ID
     */
    public Lecturer findById(String lecturerId) {
        String sql = "SELECT * FROM lecturer WHERE lecturer_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, lecturerId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToLecturer(rs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm giảng viên: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lấy danh sách tất cả giảng viên
     */
    public List<Lecturer> findAll() {
        List<Lecturer> lecturers = new ArrayList<>();
        String sql = "SELECT * FROM lecturer ORDER BY lecturer_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                lecturers.add(mapResultSetToLecturer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách giảng viên: " + e.getMessage());
        }
        return lecturers;
    }

    /**
     * Tìm giảng viên theo tên
     */
    public List<Lecturer> findByName(String name) {
        List<Lecturer> lecturers = new ArrayList<>();
        String sql = "SELECT * FROM lecturer WHERE full_name LIKE ? ORDER BY lecturer_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                lecturers.add(mapResultSetToLecturer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm giảng viên theo tên: " + e.getMessage());
        }
        return lecturers;
    }

    /**
     * Tìm giảng viên theo khoa
     */
    public List<Lecturer> findByDepartment(String departmentId) {
        List<Lecturer> lecturers = new ArrayList<>();
        String sql = "SELECT * FROM lecturer WHERE department_id=? ORDER BY lecturer_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, departmentId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                lecturers.add(mapResultSetToLecturer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm giảng viên theo khoa: " + e.getMessage());
        }
        return lecturers;
    }

    /**
     * Chuyển đổi ResultSet thành Lecturer object
     */
    private Lecturer mapResultSetToLecturer(ResultSet rs) throws SQLException {
        Lecturer lecturer = new Lecturer();
        lecturer.setLecturerId(rs.getString("lecturer_id"));
        lecturer.setFullName(rs.getString("full_name"));
        lecturer.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        lecturer.setGender(rs.getString("gender"));
        lecturer.setPhone(rs.getString("phone"));
        lecturer.setEmail(rs.getString("email"));
        lecturer.setAddress(rs.getString("address"));
        lecturer.setDepartmentId(rs.getString("department_id"));
        lecturer.setDegree(rs.getString("degree"));
        lecturer.setSpecialization(rs.getString("specialization"));
        lecturer.setHireDate(rs.getDate("hire_date").toLocalDate());
        lecturer.setStatus(rs.getString("status"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            lecturer.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            lecturer.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return lecturer;
    }
}
