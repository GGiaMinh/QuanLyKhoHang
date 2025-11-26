/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package chezis.sof203;

import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.View.LoginForm;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLInvalidAuthorizationSpecException;

/**
 *
 * @author chez1s
 */
public class SOF203Assignment {

    public static void main(String[] args) {
        try (Connection conn = ConnectorHelper.getConnection()) {
            System.out.println("Connected Success Fully To Database");
            LoginForm panel = new LoginForm();
            panel.setVisible(true);
        } catch(SQLInvalidAuthorizationSpecException e1) {
            AnnounceLib.announceErr("Kết nối CSDL có vấn đề !");
        } catch (SQLException ex) {
            System.out.println("Err : " + ex);
        }
    }
}
