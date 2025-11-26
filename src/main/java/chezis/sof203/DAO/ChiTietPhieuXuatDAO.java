package chezis.sof203.DAO;

import chezis.sof203.Model.ChiTietPhieuXuat;
import chezis.sof203.Conn.ConnectorHelper;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public interface ChiTietPhieuXuatDAO {

    public static List<ChiTietPhieuXuat> getCTPXByMaPX(String maPX) {
        List<ChiTietPhieuXuat> danhSachCTPX = new ArrayList<>();
        String sql = "{CALL getCTPX(?)}";

        try (Connection conn = ConnectorHelper.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setString(1, maPX);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                // Sử dụng tên cột thay vì chỉ số cột
//                ChiTietPhieuXuat ctpx2 = new ChiTietPhieuXuat(
//                        rs.getString("MaMay"),  // Giả sử cột "MaMay"
//                        rs.getString("TenMay"),  // Giả sử cột "TenMay"
//                        rs.getInt("SoLuong"),    // Giả sử cột "SoLuong"
//                        rs.getBigDecimal("DonGia"), // Giả sử cột "DonGia"
//                        rs.getBigDecimal("TongTien") // Giả sử cột "TongTien"
//                );
                
                ChiTietPhieuXuat ctpx = new ChiTietPhieuXuat(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getBigDecimal(4),
                        rs.getBigDecimal(5)
                );
                        
                danhSachCTPX.add(ctpx);
            }
        } catch (SQLException e) {
            // Thông báo lỗi rõ ràng hơn và log lỗi
            System.err.println("Lỗi khi thực thi thủ tục gọi getCTPX: " + e.getMessage());
            e.printStackTrace();
        }

        return danhSachCTPX;
    }
}
