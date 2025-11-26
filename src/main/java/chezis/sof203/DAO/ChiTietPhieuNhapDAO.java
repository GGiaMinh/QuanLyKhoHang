/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.ChiTietPhieuNhap;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

/**
 *
 * @author Hanna
 */
public interface ChiTietPhieuNhapDAO {

    public static List<ChiTietPhieuNhap> getCTPNByMaPN(String maPN) {
    List<ChiTietPhieuNhap> danhSachCTPN = new ArrayList<>();
    String sql = "{CALL getCTPN(?)}"; // Gọi stored procedure và truyền tham số

    try (Connection conn = ConnectorHelper.getConnection(); CallableStatement cs = conn.prepareCall(sql)) {
        cs.setString(1, maPN); // Truyền tham số vào stored procedure
        ResultSet rs = cs.executeQuery();

        // In danh sách cột để kiểm tra thứ tự
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();


        // Duyệt qua ResultSet và thêm vào danh sách
        while (rs.next()) {
            // Lấy dữ liệu theo chỉ số cột
            String maMay = rs.getString(1);  // Thứ tự cột 1: maMay
            String tenMay = rs.getString(2); // Thứ tự cột 2: tenMay
            int soLuong = rs.getInt(3);      // Thứ tự cột 3: soLuong
            BigDecimal donGia = rs.getBigDecimal(4); // Thứ tự cột 4: donGia
            BigDecimal tongTien = rs.getBigDecimal(5); // Thứ tự cột 5: tongTien

            // Tạo đối tượng ChiTietPhieuNhap với 5 tham số (BỎ maPhieu)
            ChiTietPhieuNhap ctpn = new ChiTietPhieuNhap(maMay, tenMay, soLuong, donGia, tongTien);
            danhSachCTPN.add(ctpn); // Thêm vào danh sách
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return danhSachCTPN;
}


}
