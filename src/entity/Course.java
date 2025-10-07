package entity;

import java.time.LocalDateTime;

/**
 * Entity class cho bảng Course
 * Tương ứng với cấu trúc database course
 */
public class Course {
    private String courseId;
    private String courseName;
    private String description;
    private int credits;
    private String lecturerId;
    private String departmentId;
    private String semesterId;
    private int maxStudents;
    private int enrolledStudents;
    private String room;
    private String schedule;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public Course() {}

    public Course(String courseId, String courseName, String description, int credits,
                  String lecturerId, String departmentId, String semesterId,
                  int maxStudents, int enrolledStudents, String room, String schedule, String status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.credits = credits;
        this.lecturerId = lecturerId;
        this.departmentId = departmentId;
        this.semesterId = semesterId;
        this.maxStudents = maxStudents;
        this.enrolledStudents = enrolledStudents;
        this.room = room;
        this.schedule = schedule;
        this.status = status;
    }

    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(String lecturerId) {
        this.lecturerId = lecturerId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(int enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", description='" + description + '\'' +
                ", credits=" + credits +
                ", lecturerId='" + lecturerId + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", semesterId='" + semesterId + '\'' +
                ", maxStudents=" + maxStudents +
                ", enrolledStudents=" + enrolledStudents +
                ", room='" + room + '\'' +
                ", schedule='" + schedule + '\'' +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
