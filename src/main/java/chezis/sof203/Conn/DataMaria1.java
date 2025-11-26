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
public class DataMaria1 {
    
    // Để vô secret, file riêng hay gì đó anh bsquocthien nói
    
    public static String SQL_Url = "ECzZ3sMPHwMajPr1G4yyBAeqpx7GAyW4BZ/WIb3kOMB8fxTE7xdEUyBd8xa3uzPf";
    public static String SQL_Port = "3306";
    public static String SQL_Database = "uHiVdIsNV6IXrwaQNfmQ5F65Yav/ixEiLIJkujS/QtTRASlsQNqP80S0Yss27KkB";
    public static String SQL_User = AES256.decrypt("j/3c9vxPM/F9kXv0/P7704xTUv1hT7N/zBYkC17b+NA=", System.getenv("secretKey"), System.getenv("salt"));
    public static String SQL_Password = AES256.decrypt("f1BmXAQDuFl9yHu9m6H9Bq4fymyzl3W7OF9gGCdgses=", System.getenv("secretKey"), System.getenv("salt"));
    static final String ConnectURL = ( "jdbc:mariadb://" + AES256.decrypt(SQL_Url, System.getenv("secretKey"), System.getenv("salt")) + ":" + SQL_Port + "/" + AES256.decrypt(SQL_Database, System.getenv("secretKey"), System.getenv("salt")) );
    
}
