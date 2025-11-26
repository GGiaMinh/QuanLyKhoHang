/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.ChiTietPhieuXuat;
import java.math.BigDecimal;
import java.util.*;
import java.sql.*;

/**
 *
 * @author Chezis P
 */
public interface XuatHangDAO {
    
    default String getCurrentDate() {
        String SQL = "SELECT CURDATE()";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {

            if (rs.next()) { // Kiểm tra xem có kết quả không
                return rs.getString(1); // Trả về giá trị cột đầu tiên
            } else {
                return null; // Không có kết quả
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

      // Đảm bảo phương thức createPhieuXuat là static
    public static boolean createPhieuXuat(String maPhieuXuat, String nguoiTao, BigDecimal tongTien, List<ChiTietPhieuXuat> chiTietList) {
        String sqlPhieuXuat = "INSERT INTO PhieuXuat (maPhieu, nguoiTao, thoiGianTao, tongTien) VALUES (?, ?, NOW(), ?)";
        try (Connection conn = ConnectorHelper.getConnection(); 
             PreparedStatement psPhieuXuat = conn.prepareStatement(sqlPhieuXuat)) {

            conn.setAutoCommit(false); // Bắt đầu giao dịch

            psPhieuXuat.setString(1, maPhieuXuat);
            psPhieuXuat.setString(2, nguoiTao);
            psPhieuXuat.setBigDecimal(3, tongTien);
            psPhieuXuat.executeUpdate();

            String sqlChiTiet = "INSERT INTO ChiTietPhieuXuat (maPhieu, maMay, soLuong, donGia, tongTien) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement psChiTiet = conn.prepareStatement(sqlChiTiet)) {
                for (ChiTietPhieuXuat chiTiet : chiTietList) {
                    psChiTiet.setString(1, chiTiet.getMaPhieu());
                    psChiTiet.setString(2, chiTiet.getMaMay());
                    psChiTiet.setInt(3, chiTiet.getSoLuong());
                    psChiTiet.setBigDecimal(4, chiTiet.getDonGia());
                    psChiTiet.setBigDecimal(5, chiTiet.getTongTien());
                    psChiTiet.addBatch();
                }
                psChiTiet.executeBatch();
            }

            conn.commit(); // Cam kết giao dịch nếu tất cả thao tác thành công
            return true;
        } catch (SQLException e) {
            return false;
        }
    }
    public static String getMaxMaPhieuXuat() {
        String sql = "SELECT MAX(maPhieu) as maxMaPhieu FROM PhieuXuat";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getString("maxMaPhieu");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
