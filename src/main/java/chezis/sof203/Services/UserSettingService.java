/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.Encrypt.AES256;
import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.SettingDAO;
import java.util.List;

/**
 *
 * @author Chezis P
 */
public class UserSettingService {
    
    public List initSettingData() {
        List<Object> list = SettingDAO.getBaseUsersAndRoles();
        return list;
    }
    
    public String getUserRole(String userInput) {
        return SettingDAO.getUserRole(userInput);
    }
    
    public boolean changeCurrentUserPassword(String username, String currPass, String newPass, String newRepass) {
                
        if ( !newRepass.equals(newPass) ) {
            AnnounceLib.announceErr("Mật khẩu mới không trùng nhau !");
            return false;
        }
        
        boolean b = SettingDAO.checkUserPassword(username, currPass, newPass);
        if ( b == true ) {
            AnnounceLib.announceInfo("Đã thay đổi mật khẩu ! Vui lòng đăng nhập lại.");
            return b;
        }
                
        
        return false;
    }
    
    public boolean createAccount(String username, String password, String role) {
        
        if ( username.equals("abc") ) {
            AnnounceLib.announceWar("Bạn chưa thay đổi username !");
            return false;
        }
        
        if ( username.contains(" ") ) {
            AnnounceLib.announceWar("Trong username của bạn có khoảng trống !");
            return false;
        }
        
        if ( username.isEmpty() || username.isBlank() ) {
            AnnounceLib.announceWar("Username không được bỏ trống !");
            return false;
        }
        
        if ( password.equals("password001") ) {
            AnnounceLib.announceWar("Bạn chưa thay đổi password !");
            return false;
        }
        
        if ( password.length() < 8 || password.length() > 24 ) {
            AnnounceLib.announceWar("Passowrd phải từ 8 tới 24 kí tự !");
            return false;
        }
        
        password = AES256.encrypt(password, "mySecret001", "salt01");
        
        boolean b = SettingDAO.createAccount(username, password, role);
        if ( b == true ) {
            AnnounceLib.announceInfo("<html>Tài khoản <u>" + username + "</u> được tạo thành công !</html>");
            return b;
        }
        
        return false;
    }
    
}
