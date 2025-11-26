/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package chezis.sof203.View;

import chezis.sof203.Services.LoginService;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Cursor;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

/**
 *
 * @author Chezis P
 */
public class LoginForm extends javax.swing.JFrame {

    LoginService service;

    public LoginForm() {
        service = new LoginService();
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Login - KhoHangManagement");
        this.setResizable(false);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                switch (JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thoát chương trình ?", "Asking Client", JOptionPane.YES_NO_OPTION)) {
                    case JOptionPane.YES_OPTION:
                        System.exit(0);
                    case JOptionPane.NO_OPTION:
                        break;
                    default:
                        break;
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtUsername = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        imgPanel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtUsername.setText("Username");
        txtUsername.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));
        txtUsername.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtUsernameKeyPressed(evt);
            }
        });
        getContentPane().add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 340, 230, 50));

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtPassword.setText("abcabcac");
        txtPassword.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));
        txtPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPasswordKeyPressed(evt);
            }
        });
        getContentPane().add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, 230, 50));

        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 340, 180, 120));

        imgPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/backgroundIMG.png"))); // NOI18N
        imgPanel.setPreferredSize(new java.awt.Dimension(400, 500));
        getContentPane().add(imgPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void openIndexForm(String username) {

        try {
            // Đặt Look and Feel bằng FlatLaf
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        JDialog splash = new JDialog();
        splash.setTitle("Đang tải...");
        splash.setSize(500, 200);
        splash.setLocationRelativeTo(null);  // Vị trí giữa màn hình
        splash.add(new JLabel("<html><font size='8'>Đăng nhập thành công!</font><hr><font size='6'>Vui lòng chờ, dữ liệu đang được tải...</font></html>", SwingConstants.CENTER));
        splash.setResizable(false);

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        splash.setVisible(true);

        this.dispose();
        new Thread(() -> {
            IndexForm indexForm = new IndexForm(username);

//            try {
//                Thread.sleep(2000); // Giả bộ load dữ liệu
//            } catch (InterruptedException ex) {
//                Logger.getLogger(LoginForm.class.getName()).log(Level.SEVERE, null, ex);
//            }
            splash.dispose();
            setCursor(Cursor.getDefaultCursor());
            indexForm.setVisible(true);
        }).start();
    }

    private void submit() {
        boolean b = service.submit(String.valueOf(txtUsername.getText()), String.valueOf(txtPassword.getPassword()));
        if (b) {
            openIndexForm(txtUsername.getText());
        }
    }

    private void txtUsernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtUsernameKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            submit();
        }
        if (evt.getKeyCode() == KeyEvent.VK_DELETE) {
            txtUsername.setText(null);
        }
    }//GEN-LAST:event_txtUsernameKeyPressed

    private void txtPasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPasswordKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            submit();
        }
        if (evt.getKeyCode() == KeyEvent.VK_DELETE) {
            txtPassword.setText(null);
        }
    }//GEN-LAST:event_txtPasswordKeyPressed

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        submit();
    }//GEN-LAST:event_jLabel1MouseClicked

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        LoginForm frame = new LoginForm();
        frame.setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imgPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
