/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.ExtendsLibrary;

import javax.swing.JOptionPane;

/**
 *
 * @author Chezis P
 */
public class AnnounceLib {
    
    public static void announceErr(String s) {
        JOptionPane.showMessageDialog(null, s, "Error Message", JOptionPane.ERROR_MESSAGE);
        return;
    }
    public static void announceWar(String s) {
        JOptionPane.showMessageDialog(null, s, "Warning Message", JOptionPane.WARNING_MESSAGE);
        return;
    }
    public static void announceInfo(String s) {
        JOptionPane.showMessageDialog(null, s, "Infomation Message", JOptionPane.INFORMATION_MESSAGE);
        return;
    }
    
    public static int announceConfirm(String s) {
        return JOptionPane.showConfirmDialog(null, s, "Asking Client", JOptionPane.YES_NO_OPTION);
    }
    
    public static String announceInput(String s) {
        return JOptionPane.showInputDialog(s);
    }
    
}
