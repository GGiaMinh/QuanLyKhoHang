/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package chezis.sof203.View;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Model.ChiTietPhieuNhap;
import chezis.sof203.Model.ChiTietPhieuXuat;
import chezis.sof203.Model.PhieuNhap;
import chezis.sof203.Model.PhieuXuat;
import chezis.sof203.Model.ThongKe_Phieu;
import chezis.sof203.Services.NhapHangService;
import chezis.sof203.Services.PhieuNhapService;
import chezis.sof203.Services.PhieuXuatService;
import chezis.sof203.Services.ThongKeService;
import java.text.DecimalFormat;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Hanna
 */
public class ThongKePhieu_Features extends javax.swing.JFrame {

    private DefaultTableModel modelTK_Phieu;
    private ThongKeService serviceThongKe;
    private PhieuNhapService servicePhieuNhap;
    private PhieuXuatService servicePhieuXuat;
    private final DecimalFormat vndCurrency = new DecimalFormat("#,##0");

    // Constructor mặc định
    public ThongKePhieu_Features() {
        initComponents();  // Khởi tạo giao diện mặc định
        setLocationRelativeTo(null);
        disableInputField();
        serviceThongKe = new ThongKeService();
        servicePhieuNhap = new PhieuNhapService();
        servicePhieuXuat = new PhieuXuatService();

    }

    public void disableInputField() {
        txtmaPhieu_PN.setEditable(false);
        txtNguoiTao_PN.setEditable(false);
        txtThoigiantao_PN.setEditable(false);
        txtTKPhieu_NCC.setEditable(false);
        txtTongtien_PN.setEditable(false);
    }

    public void updateThongKePhieuData(String maPhieu, String nguoiTao, String thoiGianTao, String tongTien) {
        txtmaPhieu_PN.setText(maPhieu);          // Mã phiếu
        txtNguoiTao_PN.setText(nguoiTao);        // Người tạo
        txtThoigiantao_PN.setText(thoiGianTao);  // Thời gian tạo
        txtTongtien_PN.setText(tongTien);        // Tổng tiền
    }

    // Constructor nhận tham số
    public ThongKePhieu_Features(String title, int index, ThongKe_Phieu phieu, boolean isEditable) {
        initComponents();
        setTitle(title + " " + phieu.getMaPhieu());

        // Cập nhật các trường với thông tin phiếu
        txtmaPhieu_PN.setText(phieu.getMaPhieu());
        txtNguoiTao_PN.setText(phieu.getNguoiTao());
        txtThoigiantao_PN.setText(phieu.getThoiGianTao().toString());
        txtTongtien_PN.setText(vndCurrency.format(phieu.getTongTien()));

    }

public void setData(String maPhieu, List<?> chiTietList, boolean isPhieuNhap) {
    // Hiển thị dữ liệu chi tiết phiếu lên bảng
    DefaultTableModel model = (DefaultTableModel) tbl_TKPhieu_mayTinh.getModel();
    model.setRowCount(0); // Xóa dữ liệu cũ

    int stt = 1;
    for (Object chiTiet : chiTietList) {
        if (chiTiet instanceof ChiTietPhieuNhap) {
            ChiTietPhieuNhap ctpn = (ChiTietPhieuNhap) chiTiet;
            model.addRow(new Object[] {
                stt++, 
                ctpn.getMaMay(), 
                ctpn.getTenMay(), 
                ctpn.getSoLuong(), 
                vndCurrency.format(ctpn.getDonGia()), 
                vndCurrency.format(ctpn.getTongTien())
            });
        } else if (chiTiet instanceof ChiTietPhieuXuat) {
            ChiTietPhieuXuat ctpXuat = (ChiTietPhieuXuat) chiTiet;
            model.addRow(new Object[] {
                stt++, 
                ctpXuat.getMaMay(), 
                ctpXuat.getTenMay(), 
                ctpXuat.getSoLuong(), 
                vndCurrency.format(ctpXuat.getDonGia()), 
                vndCurrency.format(ctpXuat.getTongTien())
            });
        }
    }

    // Hiển thị thông tin Nhà Cung Cấp
    if (isPhieuNhap) {
        PhieuNhap phieuNhap = servicePhieuNhap.getPhieuNhapByMaPN(maPhieu); // Lấy thông tin Phiếu Nhập
        if (phieuNhap != null) {
            // Cập nhật thông tin NCC vào trường txtTKPhieu_NCC
            txtTKPhieu_NCC.setText(phieuNhap.getNhaCC());
        }
    } else {
        PhieuXuat phieuXuat = servicePhieuXuat.getPhieuXuatByMaPX(maPhieu); // Lấy thông tin Phiếu Xuất
        if (phieuXuat != null) {
            // Nếu là phiếu xuất, bạn có thể thay đổi logic để hiển thị thông tin khác (nếu có)
            txtTKPhieu_NCC.setText("Không có NCC");  // Hoặc một thông báo khác nếu là Phiếu Xuất
        }
    }
}


public void showDetail(String maPhieu, boolean isPhieuNhap) {
    try {
        if (isPhieuNhap) {
            // Nếu là Phiếu Nhập
            PhieuNhap phieuNhap = servicePhieuNhap.getPhieuNhapByMaPN(maPhieu);  // Lấy phiếu nhập từ dịch vụ
            if (phieuNhap == null) {
                AnnounceLib.announceErr("Không tìm thấy phiếu nhập với mã: " + maPhieu);
                return;
            }

            // Lấy chi tiết phiếu nhập
            List<ChiTietPhieuNhap> chiTietList = servicePhieuNhap.getChiTietPhieuNhapByMaPN(maPhieu);
            if (chiTietList == null || chiTietList.isEmpty()) {
                AnnounceLib.announceErr("Không tìm thấy chi tiết phiếu nhập cho mã: " + maPhieu);
                return;
            }

            // Tạo đối tượng ThongKePhieu_Features và truyền dữ liệu
            ThongKePhieu_Features thongKePhieu = new ThongKePhieu_Features();
            thongKePhieu.setData(maPhieu, chiTietList, isPhieuNhap);  // Truyền dữ liệu cho form
            thongKePhieu.setVisible(true);

        } else {
            // Nếu là Phiếu Xuất
            PhieuXuat phieuXuat = servicePhieuXuat.getPhieuXuatByMaPX(maPhieu);  // Lấy phiếu xuất từ dịch vụ
            if (phieuXuat == null) {
                AnnounceLib.announceErr("Không tìm thấy phiếu xuất với mã: " + maPhieu);
                return;
            }

            // Lấy chi tiết phiếu xuất
            List<ChiTietPhieuXuat> chiTietList = servicePhieuXuat.getChiTietPhieuXuatByMaPX(maPhieu);
            if (chiTietList == null || chiTietList.isEmpty()) {
                AnnounceLib.announceErr("Không tìm thấy chi tiết phiếu xuất cho mã: " + maPhieu);
                return;
            }

            // Tạo đối tượng ThongKePhieu_Features và truyền dữ liệu
            ThongKePhieu_Features thongKePhieu = new ThongKePhieu_Features();
            thongKePhieu.setData(maPhieu, chiTietList, isPhieuNhap);  // Truyền dữ liệu cho form
            thongKePhieu.setVisible(true);
        }

    } catch (Exception e) {
        e.printStackTrace();
        AnnounceLib.announceErr("Đã xảy ra lỗi: " + e.getMessage());
    }
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTenMay = new javax.swing.JLabel();
        txtThoigiantao_PN = new javax.swing.JTextField();
        txtmaPhieu_PN = new javax.swing.JTextField();
        lblTenMay1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblMainText = new javax.swing.JLabel();
        lblMaMay = new javax.swing.JLabel();
        txtNguoiTao_PN = new javax.swing.JTextField();
        txtTongtien_PN = new javax.swing.JTextField();
        Ram = new javax.swing.JLabel();
        lblMaMay1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_TKPhieu_mayTinh = new javax.swing.JTable();
        lblTenMay2 = new javax.swing.JLabel();
        txtTKPhieu_NCC = new javax.swing.JTextField();

        lblTenMay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTenMay.setText("Tên nhà cung cấp");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocation(new java.awt.Point(0, 0));

        txtThoigiantao_PN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtThoigiantao_PN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtThoigiantao_PNMouseClicked(evt);
            }
        });

        txtmaPhieu_PN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtmaPhieu_PN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtmaPhieu_PNMouseClicked(evt);
            }
        });
        txtmaPhieu_PN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmaPhieu_PNActionPerformed(evt);
            }
        });

        lblTenMay1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTenMay1.setText("Mã phiếu");

        jPanel1.setBackground(new java.awt.Color(253, 198, 7));

        lblMainText.setBackground(new java.awt.Color(255, 255, 255));
        lblMainText.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        lblMainText.setText("Chi tiết phiếu");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(208, 208, 208)
                .addComponent(lblMainText)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblMainText)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        lblMaMay.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMaMay.setText("Thời gian tạo");

        txtNguoiTao_PN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNguoiTao_PN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNguoiTao_PNMouseClicked(evt);
            }
        });

        txtTongtien_PN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTongtien_PN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtTongtien_PNMouseClicked(evt);
            }
        });

        Ram.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Ram.setText("Tổng tiền");

        lblMaMay1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMaMay1.setText("Người tạo");

        tbl_TKPhieu_mayTinh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã máy", "Tên máy", "Số lượng", "Đơn giá", "Thành tiền"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tbl_TKPhieu_mayTinh);
        if (tbl_TKPhieu_mayTinh.getColumnModel().getColumnCount() > 0) {
            tbl_TKPhieu_mayTinh.getColumnModel().getColumn(0).setResizable(false);
            tbl_TKPhieu_mayTinh.getColumnModel().getColumn(1).setResizable(false);
            tbl_TKPhieu_mayTinh.getColumnModel().getColumn(2).setResizable(false);
            tbl_TKPhieu_mayTinh.getColumnModel().getColumn(3).setResizable(false);
            tbl_TKPhieu_mayTinh.getColumnModel().getColumn(4).setResizable(false);
            tbl_TKPhieu_mayTinh.getColumnModel().getColumn(5).setResizable(false);
        }

        lblTenMay2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTenMay2.setText("Tên nhà cung cấp");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaMay)
                    .addComponent(lblTenMay1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtmaPhieu_PN, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtThoigiantao_PN, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTenMay2)
                    .addComponent(lblMaMay1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNguoiTao_PN)
                    .addComponent(txtTKPhieu_NCC, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(Ram)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtTongtien_PN, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(lblTenMay1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMaMay1)
                            .addComponent(txtNguoiTao_PN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtmaPhieu_PN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtThoigiantao_PN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblMaMay)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lblTenMay2))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTKPhieu_NCC, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Ram)
                    .addComponent(txtTongtien_PN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtThoigiantao_PNMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtThoigiantao_PNMouseClicked

    }//GEN-LAST:event_txtThoigiantao_PNMouseClicked

    private void txtmaPhieu_PNMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtmaPhieu_PNMouseClicked

    }//GEN-LAST:event_txtmaPhieu_PNMouseClicked

    private void txtNguoiTao_PNMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNguoiTao_PNMouseClicked

    }//GEN-LAST:event_txtNguoiTao_PNMouseClicked

    private void txtTongtien_PNMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtTongtien_PNMouseClicked

    }//GEN-LAST:event_txtTongtien_PNMouseClicked

    private void txtmaPhieu_PNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmaPhieu_PNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmaPhieu_PNActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ThongKePhieu_Features.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ThongKePhieu_Features.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ThongKePhieu_Features.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ThongKePhieu_Features.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ThongKePhieu_Features().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Ram;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMaMay;
    private javax.swing.JLabel lblMaMay1;
    private javax.swing.JLabel lblMainText;
    private javax.swing.JLabel lblTenMay;
    private javax.swing.JLabel lblTenMay1;
    private javax.swing.JLabel lblTenMay2;
    private javax.swing.JTable tbl_TKPhieu_mayTinh;
    public javax.swing.JTextField txtNguoiTao_PN;
    private javax.swing.JTextField txtTKPhieu_NCC;
    public javax.swing.JTextField txtThoigiantao_PN;
    public javax.swing.JTextField txtTongtien_PN;
    public javax.swing.JTextField txtmaPhieu_PN;
    // End of variables declaration//GEN-END:variables
}
