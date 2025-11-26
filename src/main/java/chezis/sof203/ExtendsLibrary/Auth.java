package chezis.sof203.ExtendsLibrary;

import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.ExtendsLibrary.AnnounceLib;
import java.sql.*;

public class Auth {
    private static String currentUser = null;

    // Kiểm tra đăng nhập từ cơ sở dữ liệu chỉ bằng username
    public static boolean login(String username) {
        // Truy vấn cơ sở dữ liệu để kiểm tra tên người dùng
        String query = "SELECT * FROM Admins WHERE username = ?";
        
        try (Connection conn = ConnectorHelper.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                currentUser = username;  // Đăng nhập thành công nếu tìm thấy username
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;  // Đăng nhập thất bại nếu không tìm thấy username
    }
    
    public static String roleCheck(String username) {
        String SQL = "SELECT Role FROM Admins WHERE username = ?";
        
        try (Connection conn = ConnectorHelper.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString(1);
            }
            return "";
            
        } catch (SQLException e) {
            e.printStackTrace();
            AnnounceLib.announceErr("Nhân viên không tồn tại trong hệ thống");
            return "";
        }
        
    }

    public static void logout() {
        currentUser = null;  // Đăng xuất
    }

    public static boolean isLoggedIn() {
        return currentUser != null;  // Kiểm tra nếu người dùng đang đăng nhập
    }

    public static String getCurrentUser() {
        return currentUser;
    }
}
