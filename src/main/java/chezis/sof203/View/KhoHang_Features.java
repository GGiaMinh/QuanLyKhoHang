/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package chezis.sof203.View;

import chezis.sof203.Model.MayTinh;
import chezis.sof203.Services.KhoHangService;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.Timer;
import java.util.List;

/**
 *
 * @author Chezis P
 */
public class KhoHang_Features extends javax.swing.JFrame {

    KhoHangService service;
    private boolean updateable = false;
    private IndexForm indexForm; // Lưu trữ instance của IndexForm
    
    public KhoHang_Features() {
        this.service = new KhoHangService();
        initComponents();
        setDefaultComponents();
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // Thêm Timer để khởi tạo IndexForm sau 1 giây
        Timer timer = new Timer(1, e -> {
            indexForm = new IndexForm(IndexForm.userName);
            indexForm.setVisible(false); // Ẩn đi ngay khi khởi tạo
        });
        timer.setRepeats(false); // Chỉ chạy một lần
        timer.start();

        // Xử lý khi đóng cửa sổ
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                dispose();
                if (indexForm != null) {
                    indexForm.setVisible(true); // Hiển thị lại IndexForm
                }
            }
        });
        initMaMayData();
    }
    
    private void initMaMayData() {
        lblMaMay.setText("Loại máy");
        List<String> mmList = service.getAllMaMay();
        cboKhoHangF_MaMay.removeAllItems();
        for ( String x : mmList ) {
            cboKhoHangF_MaMay.addItem(x);
        }
    }
    
    public KhoHang_Features(String mainText, MayTinh mt, boolean isEdit) {
        initComponents();
        setDefaultComponents();
        cboKhoHangF_MaMay.setVisible(false);
        if ( isEdit == false ) {
            lblMainText.setLocation(140, 21);
            lblMainText.setText(mainText); 
            
            txtMaMay.setText(mt.getMaMay());
            txtCpu.setText(mt.getTenCPU());
            txtTenMay.setText(mt.getTenMay());
            txtSoLuong.setText(String.valueOf(mt.getSoLuong()));
            txtGiaTien.setText(String.valueOf(mt.getGiaTien()));
            txtTSRAM.setText(mt.getTsRam());
            txtOCung.setText(String.valueOf(mt.getRom()));
            
            txtMaMay.setEnabled(false);
            txtCpu.setEnabled(false);
            txtTenMay.setEnabled(false);
            txtSoLuong.setEnabled(false);
            txtGiaTien.setEnabled(false);
            txtTSRAM.setEnabled(false);
            txtOCung.setEnabled(false);
            btnAdd.setVisible(false);
        } else {
            updateable = true;
            txtMaMay.setEditable(false);
            btnAdd.setText("Cập nhật");
            lblMainText.setLocation(100, 21);
            lblMainText.setText(mainText);
            txtMaMay.setText(mt.getMaMay());
            txtCpu.setText(mt.getTenCPU());
            txtTenMay.setText(mt.getTenMay());
            txtSoLuong.setText(String.valueOf(mt.getSoLuong()));
            txtGiaTien.setText(String.valueOf(mt.getGiaTien()));
            txtTSRAM.setText(mt.getTsRam());
            txtOCung.setText(String.valueOf(mt.getRom()));
            addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    dispose();
                    IndexForm form = new IndexForm(IndexForm.userName);
                    form.setVisible(true);
                }
            });
        }
    }
    
    private void setDefaultComponents() {
        setResizable(false);
        setLocationRelativeTo(null);
        setTitle("Kho Hàng");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblMainText = new javax.swing.JLabel();
        lblMaMay = new javax.swing.JLabel();
        cboKhoHangF_MaMay = new javax.swing.JComboBox<>();
        txtMaMay = new javax.swing.JTextField();
        txtTenMay = new javax.swing.JTextField();
        lblTenMay = new javax.swing.JLabel();
        soLuong = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        giaTien = new javax.swing.JLabel();
        txtGiaTien = new javax.swing.JTextField();
        txtCpu = new javax.swing.JTextField();
        txtTSRAM = new javax.swing.JTextField();
        Ram = new javax.swing.JLabel();
        soLuong1 = new javax.swing.JLabel();
        txtOCung = new javax.swing.JTextField();
        lblMaMay1 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(253, 198, 7));

        lblMainText.setBackground(new java.awt.Color(255, 255, 255));
        lblMainText.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblMainText.setText("Thêm Máy Tính Mới");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(108, 108, 108)
                .addComponent(lblMainText)
                .addContainerGap(291, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(lblMainText)
                .addGap(24, 24, 24))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 627, -1));

        lblMaMay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMaMay.setText("Mã máy");
        getContentPane().add(lblMaMay, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 99, -1, -1));

        cboKhoHangF_MaMay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cboKhoHangF_MaMay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(cboKhoHangF_MaMay, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 300, 30));

        txtMaMay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtMaMay.setText("mac010");
        txtMaMay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtMaMayMouseClicked(evt);
            }
        });
        getContentPane().add(txtMaMay, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 126, 295, -1));

        txtTenMay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTenMay.setText("Macbook Pro M3 Max");
        txtTenMay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtTenMayMouseClicked(evt);
            }
        });
        getContentPane().add(txtTenMay, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 186, 295, -1));

        lblTenMay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTenMay.setText("Tên máy");
        getContentPane().add(lblTenMay, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 159, -1, -1));

        soLuong.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        soLuong.setText("Số lượng ( số )");
        getContentPane().add(soLuong, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 219, -1, -1));

        txtSoLuong.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSoLuong.setText("120");
        txtSoLuong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtSoLuongMouseClicked(evt);
            }
        });
        getContentPane().add(txtSoLuong, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 246, 295, -1));

        giaTien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        giaTien.setText("Giá tiền ( số )");
        getContentPane().add(giaTien, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 285, -1, -1));

        txtGiaTien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtGiaTien.setText("89000000");
        txtGiaTien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtGiaTienMouseClicked(evt);
            }
        });
        getContentPane().add(txtGiaTien, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 312, 295, -1));

        txtCpu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCpu.setText("M3 Max");
        txtCpu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtCpuMouseClicked(evt);
            }
        });
        getContentPane().add(txtCpu, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 126, 290, -1));

        txtTSRAM.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTSRAM.setText("64 Gb");
        txtTSRAM.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtTSRAMMouseClicked(evt);
            }
        });
        getContentPane().add(txtTSRAM, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 186, 290, -1));

        Ram.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Ram.setText("Thông số ram");
        getContentPane().add(Ram, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 159, -1, -1));

        soLuong1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        soLuong1.setText("Ổ cứng ( số )");
        getContentPane().add(soLuong1, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 219, -1, -1));

        txtOCung.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtOCung.setText("1024");
        txtOCung.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtOCungMouseClicked(evt);
            }
        });
        getContentPane().add(txtOCung, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 246, 290, -1));

        lblMaMay1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMaMay1.setText("CPU");
        getContentPane().add(lblMaMay1, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 99, -1, -1));

        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(253, 198, 7));
        btnAdd.setText("THÊM MÁY TÍNH");
        btnAdd.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 198, 7), 1, true));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 285, 290, 61));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaMayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMaMayMouseClicked
        if (updateable == true) {
            return;
        }
        txtMaMay.setText(null);
    }//GEN-LAST:event_txtMaMayMouseClicked

    private void txtTenMayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtTenMayMouseClicked
        if (updateable == true) {
            return;
        }
        txtTenMay.setText(null);
    }//GEN-LAST:event_txtTenMayMouseClicked

    private void txtSoLuongMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtSoLuongMouseClicked
        if (updateable == true) {
            return;
        }
        txtSoLuong.setText(null);
    }//GEN-LAST:event_txtSoLuongMouseClicked

    private void txtGiaTienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtGiaTienMouseClicked
        if (updateable == true) {
            return;
        }
        txtGiaTien.setText(null);
    }//GEN-LAST:event_txtGiaTienMouseClicked

    private void txtCpuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtCpuMouseClicked
        if (updateable == true) {
            return;
        }
        txtCpu.setText(null);
    }//GEN-LAST:event_txtCpuMouseClicked

    private void txtTSRAMMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtTSRAMMouseClicked
        if (updateable == true) {
            return;
        }
        txtTSRAM.setText(null);
    }//GEN-LAST:event_txtTSRAMMouseClicked

    private void txtOCungMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtOCungMouseClicked
        if (updateable == true) {
            return;
        }
        txtOCung.setText(null);
    }//GEN-LAST:event_txtOCungMouseClicked

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        service = new KhoHangService();
        // maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, oCung

        if (updateable == false) {
            if (service.addMayTinh((String) cboKhoHangF_MaMay.getSelectedItem(), txtTenMay.getText(), txtSoLuong.getText(), txtGiaTien.getText(), txtCpu.getText(), txtTSRAM.getText(), txtOCung.getText()) == true) {
                this.dispose();
                IndexForm form = new IndexForm(IndexForm.userName);
                form.setVisible(true);
            }
        } else {
            if (service.capNhatMayTinh(txtMaMay.getText(), txtTenMay.getText(), txtSoLuong.getText(), txtGiaTien.getText(), txtCpu.getText(), txtTSRAM.getText(), txtOCung.getText()) == true) {
                this.dispose();
                IndexForm form = new IndexForm(IndexForm.userName);
                form.setVisible(true);
            }
        }
        
        
    }//GEN-LAST:event_btnAddActionPerformed

    public static void main(String args[]) {
        FlatLightLaf.setup();
        new KhoHang_Features().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Ram;
    private javax.swing.JButton btnAdd;
    private javax.swing.JComboBox<String> cboKhoHangF_MaMay;
    private javax.swing.JLabel giaTien;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblMaMay;
    private javax.swing.JLabel lblMaMay1;
    private javax.swing.JLabel lblMainText;
    private javax.swing.JLabel lblTenMay;
    private javax.swing.JLabel soLuong;
    private javax.swing.JLabel soLuong1;
    private javax.swing.JTextField txtCpu;
    private javax.swing.JTextField txtGiaTien;
    private javax.swing.JTextField txtMaMay;
    private javax.swing.JTextField txtOCung;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtTSRAM;
    private javax.swing.JTextField txtTenMay;
    // End of variables declaration//GEN-END:variables
}
