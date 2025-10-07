package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class để quản lý kết nối database
 * Sử dụng Singleton pattern để đảm bảo chỉ có một connection
 */
public class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=university_management;encrypt=false;trustServerCertificate=true";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "sa123"; // Thay đổi theo cấu hình của bạn
    private static final String DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    
    private static Connection connection = null;
    
    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("Không tìm thấy MySQL Driver: " + e.getMessage());
        }
    }
    
    /**
     * Lấy connection từ database
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Kết nối database thành công!");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối database: " + e.getMessage());
            System.err.println("Vui lòng kiểm tra:");
            System.err.println("1. MySQL server đã chạy chưa?");
            System.err.println("2. Database 'university_management' đã tồn tại chưa?");
            System.err.println("3. Username và password có đúng không?");
        }
        return connection;
    }
    
    /**
     * Đóng connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Đã đóng kết nối database!");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi đóng kết nối database: " + e.getMessage());
        }
    }
    
    /**
     * Kiểm tra kết nối có hoạt động không
     * @return true nếu kết nối thành công
     */
    public static boolean testConnection() {
        try {
            Connection testConn = getConnection();
            return testConn != null && !testConn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
    
    /**
     * Tạo database nếu chưa tồn tại
     */
    public static void createDatabaseIfNotExists() {
        String createDbUrl = "jdbc:sqlserver://localhost:1433;encrypt=false;trustServerCertificate=true";
        
        try (Connection conn = DriverManager.getConnection(createDbUrl, USERNAME, PASSWORD)) {
            String createDbSql = "IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'university_management') " +
                                "CREATE DATABASE university_management";
            
            try (var stmt = conn.createStatement()) {
                stmt.executeUpdate(createDbSql);
                System.out.println("Database 'university_management' đã sẵn sàng!");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tạo database: " + e.getMessage());
        }
    }
}
