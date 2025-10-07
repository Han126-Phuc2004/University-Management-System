import controller.MenuController;
import util.DBConnection;

/**
 * Main class của ứng dụng Hệ thống Quản lý Đại học
 * Điểm khởi đầu của chương trình
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Tạo database nếu chưa tồn tại
            DBConnection.createDatabaseIfNotExists();
            
            // Khởi tạo và chạy ứng dụng
            MenuController menuController = new MenuController();
            menuController.start();
            
        } catch (Exception e) {
            System.err.println("Lỗi khởi động ứng dụng: " + e.getMessage());
            e.printStackTrace();
        }
    }
}