/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Encrypt.AES256;
import chezis.sof203.Conn.ConnectorHelper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Chezis P
 */
public interface SettingDAO {
    
    public static List getBaseUsersAndRoles() {
        String SQL = "SELECT username, Role FROM Admins";
        try (
                Connection conn = ConnectorHelper.getConnection();
                Statement stm = conn.createStatement();
                ResultSet rs = stm.executeQuery(SQL);
                ) {
            List<Object> objList = new ArrayList();
            while ( rs.next() ) {
                objList.add(new Object[]{
                    rs.getString("username"),
                    rs.getString("Role")
                });
            }
            return objList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    public static String getUserRole(String inputUsername) {
        String SQL = "SELECT Role FROM Admins WHERE username = ?";
        try (
                Connection conn = ConnectorHelper.getConnection();
                PreparedStatement prstm = conn.prepareStatement(SQL);
                ) {
            prstm.setString(1, inputUsername);
            ResultSet rs = prstm.executeQuery();

            String Role = "";
            if (rs.next()) {
                return rs.getString("Role");
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    public static boolean checkUserPassword(String username, String currPass, String newPass) {
//        String SQL = "SELECT password FROM Admins WHERE username = ? AND Admins.`password` = ?";
        String SQL = "SELECT Admins.password from Admins WHERE Admins.username = ?";
        
        try (   Connection conn = ConnectorHelper.getConnection();
                PreparedStatement prstm = conn.prepareStatement(SQL);
                ) {
            
            prstm.setString(1, username);
            ResultSet rs = prstm.executeQuery();
            String pw = "";
            if ( rs.next() ) {
                pw = AES256.decrypt(rs.getString("password"), "mySecret001", "salt01");
            }
                        
            if ( !pw.equals(currPass) ) {
                AnnounceLib.announceErr("Mật khẩu hiện tại không đúng !");
                return false;
            }
            
            String Query = "UPDATE Admins SET `password` = ? WHERE username = ?";
            try (PreparedStatement prstm2 = conn.prepareStatement(Query)) {
                prstm2.setString(1, AES256.encrypt(newPass, "mySecret001", "salt01"));
                prstm2.setString(2, username);
                prstm2.executeUpdate();
                return true;
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }     

        return false;
    }
    
    public static boolean createAccount(String Username, String Password, String Role) {
        
        String SQL = "INSERT INTO Admins(username, `password`, Role) VALUES (?, ?, ?)";
        
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL)) {
            prstm.setString(1, Username);
            prstm.setString(2, Password);
            prstm.setString(3, Role);
            prstm.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e1) {
            AnnounceLib.announceWar("Đã có tài khoản tên " + Username + " trong hệ thống !");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        return false;
    }
    
}
