/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Conn;

import chezis.sof203.Encrypt.AES256;

/**
 *
 * @author Chezis P
 */
public class DataMaria {
    
    // Để vô secret, file riêng hay gì đó anh bsquocthien nói
    
    public static String SQL_Url = "yeume-enterprise.edu.vn";
    public static String SQL_Port = "3306";
    public static String SQL_Database = "yeumeent_CongHung";
    public static String SQL_User = "yeumeent_conghung";
    public static String SQL_Password = "zMwz-vvu-izX";
    static final String ConnectURL = ( "jdbc:mariadb://" + SQL_Url + ":" + SQL_Port + "/" + SQL_Database );
    
}
