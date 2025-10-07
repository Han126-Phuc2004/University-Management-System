package repository;

import entity.Course;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class cho Course entity
 * Xử lý các thao tác CRUD với database
 */
public class CourseRepository {
    private Connection connection;

    public CourseRepository() {
        this.connection = DBConnection.getConnection();
    }

    /**
     * Thêm khóa học mới
     */
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO course (course_id, course_name, description, credits, lecturer_id, " +
                     "department_id, semester_id, max_students, enrolled_students, room, schedule, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, course.getCourseId());
            stmt.setString(2, course.getCourseName());
            stmt.setString(3, course.getDescription());
            stmt.setInt(4, course.getCredits());
            stmt.setString(5, course.getLecturerId());
            stmt.setString(6, course.getDepartmentId());
            stmt.setString(7, course.getSemesterId());
            stmt.setInt(8, course.getMaxStudents());
            stmt.setInt(9, course.getEnrolledStudents());
            stmt.setString(10, course.getRoom());
            stmt.setString(11, course.getSchedule());
            stmt.setString(12, course.getStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm khóa học: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật thông tin khóa học
     */
    public boolean updateCourse(Course course) {
        String sql = "UPDATE course SET course_name=?, description=?, credits=?, lecturer_id=?, " +
                     "department_id=?, semester_id=?, max_students=?, enrolled_students=?, room=?, " +
                     "schedule=?, status=?, updated_at=CURRENT_TIMESTAMP WHERE course_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, course.getCourseName());
            stmt.setString(2, course.getDescription());
            stmt.setInt(3, course.getCredits());
            stmt.setString(4, course.getLecturerId());
            stmt.setString(5, course.getDepartmentId());
            stmt.setString(6, course.getSemesterId());
            stmt.setInt(7, course.getMaxStudents());
            stmt.setInt(8, course.getEnrolledStudents());
            stmt.setString(9, course.getRoom());
            stmt.setString(10, course.getSchedule());
            stmt.setString(11, course.getStatus());
            stmt.setString(12, course.getCourseId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật khóa học: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa khóa học
     */
    public boolean deleteCourse(String courseId) {
        String sql = "DELETE FROM course WHERE course_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, courseId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa khóa học: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tìm khóa học theo ID
     */
    public Course findById(String courseId) {
        String sql = "SELECT * FROM course WHERE course_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, courseId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToCourse(rs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khóa học: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lấy danh sách tất cả khóa học
     */
    public List<Course> findAll() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM course ORDER BY course_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách khóa học: " + e.getMessage());
        }
        return courses;
    }

    /**
     * Tìm khóa học theo tên
     */
    public List<Course> findByName(String name) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM course WHERE course_name LIKE ? ORDER BY course_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khóa học theo tên: " + e.getMessage());
        }
        return courses;
    }

    /**
     * Tìm khóa học theo giảng viên
     */
    public List<Course> findByLecturer(String lecturerId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM course WHERE lecturer_id=? ORDER BY course_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, lecturerId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khóa học theo giảng viên: " + e.getMessage());
        }
        return courses;
    }

    /**
     * Tìm khóa học theo khoa
     */
    public List<Course> findByDepartment(String departmentId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM course WHERE department_id=? ORDER BY course_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, departmentId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khóa học theo khoa: " + e.getMessage());
        }
        return courses;
    }

    /**
     * Tìm khóa học theo học kỳ
     */
    public List<Course> findBySemester(String semesterId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM course WHERE semester_id=? ORDER BY course_id";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, semesterId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm khóa học theo học kỳ: " + e.getMessage());
        }
        return courses;
    }

    /**
     * Cập nhật số lượng sinh viên đã đăng ký
     */
    public boolean updateEnrolledStudents(String courseId, int enrolledStudents) {
        String sql = "UPDATE course SET enrolled_students=?, updated_at=CURRENT_TIMESTAMP WHERE course_id=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, enrolledStudents);
            stmt.setString(2, courseId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật số lượng sinh viên đăng ký: " + e.getMessage());
            return false;
        }
    }

    /**
     * Chuyển đổi ResultSet thành Course object
     */
    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setCourseId(rs.getString("course_id"));
        course.setCourseName(rs.getString("course_name"));
        course.setDescription(rs.getString("description"));
        course.setCredits(rs.getInt("credits"));
        course.setLecturerId(rs.getString("lecturer_id"));
        course.setDepartmentId(rs.getString("department_id"));
        course.setSemesterId(rs.getString("semester_id"));
        course.setMaxStudents(rs.getInt("max_students"));
        course.setEnrolledStudents(rs.getInt("enrolled_students"));
        course.setRoom(rs.getString("room"));
        course.setSchedule(rs.getString("schedule"));
        course.setStatus(rs.getString("status"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            course.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            course.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return course;
    }
}
