/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.LoginDAO;

/**
 *
 * @author Chezis P
 */
public class LoginService {
    
    public static boolean submit(String username, String password) {
        if ( username.equals("Username")) {
            AnnounceLib.announceErr("Chưa thay đổi Username !");
            return false;
        }
        if ( password.equals("abcabcac")) {
            AnnounceLib.announceErr("Chưa thay đổi Password !");
            return false;
        }
        if ( username.equals("") || username.isEmpty() ) {
            AnnounceLib.announceErr("Bạn chưa nhập Username !");
            return false;
        }
        if ( password.equals("") || password.isEmpty() ) {
            AnnounceLib.announceErr("Bạn chưa nhập Password !");
            return false;
        }
                
        if ( LoginDAO.checkLogin(username, password) == true ) {
            return true;
        }
        
        AnnounceLib.announceWar("Không tìm thấy tài khoản !");
        return false;
        
    }
    
}
