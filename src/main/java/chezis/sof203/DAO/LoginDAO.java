/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.Encrypt.AES256;
import chezis.sof203.Conn.ConnectorHelper;
import java.sql.*;

/**
 *
 * @author Chezis P
 */
public interface LoginDAO {
    
    // Check Login Method #1
    public static boolean checkLogin2(String username, String password) {
        String SQL = "SELECT Admins.username, Admins.password FROM Admins";
        try (
                Connection conn = ConnectorHelper.getConnection();
                Statement stm = conn.createStatement();
                ResultSet rs = stm.executeQuery(SQL);
                ) {
            while ( rs.next() ) {
                if ( username.equals(rs.getString("username"))) {
                    if ( password.equals(AES256.decrypt(rs.getString("password"), "mySecret001", "salt01"))) { // Cái này tao làm, khỏi nhìn
                        return true;
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
    
    
    // Check Login Method #2
    public static boolean checkLogin(String username, String password) {
        String SQL = "SELECT Admins.username, Admins.password FROM Admins WHERE Admins.username = ?";
        String pass = "";
        try (
                // Kết nối
                Connection conn = ConnectorHelper.getConnection();
                PreparedStatement prstm = conn.prepareStatement(SQL);
                ) {
            prstm.setString(1, username);
            
            try ( ResultSet rs = prstm.executeQuery() ) {
                while ( rs.next() ) {
                    if ( password.equals(AES256.decrypt(rs.getString("password"), "mySecret001", "salt01"))) {
                        return true;
                    }
                }
            }
            
            return false;
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
    
    // Vì sao nên dùng method 2 ? 
    // đặt trường hợp trong bảng có 1000 user, dùng method 1 sẽ kiếm 
    // từng user trong 1000 user đó, còn dùng method 2 thì sẽ trỏ 
    // đúng, nếu không có thì trả về ngay
    
}
