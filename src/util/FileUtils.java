package util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class để xử lý file operations
 * Hỗ trợ đọc/ghi CSV files
 */
public class FileUtils {
    
    /**
     * Đọc dữ liệu từ CSV file
     * @param filePath đường dẫn đến file CSV
     * @return List các dòng dữ liệu
     */
    public static List<String[]> readCSV(String filePath) {
        List<String[]> data = new ArrayList<>();
        
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Bỏ qua dòng trống
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                // Tách dữ liệu theo dấu phẩy
                String[] row = line.split(",");
                data.add(row);
            }
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc file CSV: " + e.getMessage());
        }
        
        return data;
    }
    
    /**
     * Ghi dữ liệu vào CSV file
     * @param filePath đường dẫn đến file CSV
     * @param data dữ liệu cần ghi
     * @param append true nếu muốn ghi thêm vào cuối file
     */
    public static boolean writeCSV(String filePath, List<String[]> data, boolean append) {
        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(filePath), 
                append ? java.nio.file.StandardOpenOption.APPEND : java.nio.file.StandardOpenOption.CREATE)) {
            
            for (String[] row : data) {
                writer.write(String.join(",", row));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi file CSV: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Ghi một dòng dữ liệu vào CSV file
     * @param filePath đường dẫn đến file CSV
     * @param row dữ liệu cần ghi
     * @param append true nếu muốn ghi thêm vào cuối file
     */
    public static boolean writeCSVRow(String filePath, String[] row, boolean append) {
        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(filePath), 
                append ? java.nio.file.StandardOpenOption.APPEND : java.nio.file.StandardOpenOption.CREATE)) {
            
            writer.write(String.join(",", row));
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi dòng vào file CSV: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Kiểm tra file có tồn tại không
     * @param filePath đường dẫn đến file
     * @return true nếu file tồn tại
     */
    public static boolean fileExists(String filePath) {
        return Files.exists(Paths.get(filePath));
    }
    
    /**
     * Tạo thư mục nếu chưa tồn tại
     * @param dirPath đường dẫn đến thư mục
     * @return true nếu tạo thành công hoặc đã tồn tại
     */
    public static boolean createDirectoryIfNotExists(String dirPath) {
        try {
            Path path = Paths.get(dirPath);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                System.out.println("Đã tạo thư mục: " + dirPath);
            }
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi tạo thư mục: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Đọc toàn bộ nội dung file dưới dạng text
     * @param filePath đường dẫn đến file
     * @return nội dung file
     */
    public static String readTextFile(String filePath) {
        try {
            return Files.readString(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc file text: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Ghi nội dung text vào file
     * @param filePath đường dẫn đến file
     * @param content nội dung cần ghi
     * @return true nếu ghi thành công
     */
    public static boolean writeTextFile(String filePath, String content) {
        try {
            Files.writeString(Paths.get(filePath), content);
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi file text: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Xóa file
     * @param filePath đường dẫn đến file
     * @return true nếu xóa thành công
     */
    public static boolean deleteFile(String filePath) {
        try {
            return Files.deleteIfExists(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Lỗi khi xóa file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Lấy danh sách file trong thư mục
     * @param dirPath đường dẫn đến thư mục
     * @return danh sách tên file
     */
    public static List<String> listFiles(String dirPath) {
        List<String> files = new ArrayList<>();
        try {
            Files.list(Paths.get(dirPath))
                 .filter(Files::isRegularFile)
                 .forEach(path -> files.add(path.getFileName().toString()));
        } catch (IOException e) {
            System.err.println("Lỗi khi liệt kê file: " + e.getMessage());
        }
        return files;
    }
}
