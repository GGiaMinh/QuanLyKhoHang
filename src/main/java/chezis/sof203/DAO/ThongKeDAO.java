/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.ThongKe_MayTinh;
import chezis.sof203.Model.ThongKe_Phieu;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Chezis P
 */
public interface ThongKeDAO {

    default List getMayTinhDAO(String s) {
        String SQL = "{CALL search_ThongKe_MayTinh(?)}";
        try (
                Connection conn = ConnectorHelper.getConnection(); CallableStatement cstm = conn.prepareCall(SQL);) {
            cstm.setString(1, s);
            ResultSet rs = cstm.executeQuery();
            List<ThongKe_MayTinh> mtList = new ArrayList<>();
            int stt = 0;
            int soLuongMayTinh = 0;

            while (rs.next()) {
                mtList.add(new ThongKe_MayTinh(++stt, rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4)));
                soLuongMayTinh++;
            }

            AnnounceLib.announceInfo("Tìm được " + soLuongMayTinh + " máy tính với mã " + s);

            return mtList;

        } catch (SQLException ex) {
            System.out.println("Err: " + ex);
            return null;
        }
    }

    default List get_MayTinh_LN_LX_DAO() {
        String SQL = "SELECT mt.maMay, mt.tenMay, COUNT(ctpn.maMay), COUNT(ctpx.maMay) FROM MayTinh mt LEFT JOIN ChiTietPhieuNhap ctpn ON mt.maMay = ctpn.maMay LEFT JOIN ChiTietPhieuXuat ctpx ON mt.maMay = ctpx.maMay GROUP BY mt.maMay; ";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL);) {
            int count = 0;

            List<ThongKe_MayTinh> mtList = new ArrayList<>();

            while (rs.next()) {
                mtList.add(new ThongKe_MayTinh(++count, rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4)));
            }

            return mtList;

        } catch (SQLException ex) {
            System.out.println("Err: " + ex);
            return null;
        }
    }

    default List getAllPhieuDAO() {
        String SQL = "SELECT * FROM get_all_pn_px; ";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL);) {
            List<ThongKe_Phieu> phieuList = new ArrayList<>();

            while (rs.next()) {
                phieuList.add(new ThongKe_Phieu(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDate(3),
                        rs.getDouble(4)
                ));
            }

            return phieuList;

        } catch (SQLException ex) {
            System.out.println("Err: " + ex);
            return null;
        }
    }

    public static List<ThongKe_Phieu> filterByDate(java.sql.Date fromDate, java.sql.Date toDate) {
        String SQL = "SELECT * FROM get_all_pn_px WHERE thoiGianTao >= ? AND thoiGianTao <= ?";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setDate(1, fromDate);
            ps.setDate(2, toDate);
            ResultSet rs = ps.executeQuery();
            List<ThongKe_Phieu> phieuList = new ArrayList<>();
            while (rs.next()) {
                phieuList.add(new ThongKe_Phieu(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDate(3),
                        rs.getDouble(4)
                ));
            }
            return phieuList;
        } catch (SQLException ex) {
            System.out.println("Err: " + ex);
            return null;
        }
    }

    public static List<ThongKe_Phieu> filterByPrice(double priceFrom, double priceTo) {
    String SQL = "SELECT * FROM get_all_pn_px WHERE tongTien >= ? AND tongTien <= ?";
    try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement ps = conn.prepareStatement(SQL)) {
        ps.setDouble(1, priceFrom);
        ps.setDouble(2, priceTo);
        ResultSet rs = ps.executeQuery();
        List<ThongKe_Phieu> phieuList = new ArrayList<>();
        while (rs.next()) {
            phieuList.add(new ThongKe_Phieu(
                    rs.getString(1),  // MaPhieu
                    rs.getString(2),  // NguoiTao
                    rs.getDate(3),    // ThoiGianTao
                    rs.getDouble(4)   // TongTien
            ));
        }
        return phieuList;
    } catch (SQLException ex) {
        System.out.println("Err: " + ex);
        return null;
    }
}

    
 public static List<ThongKe_Phieu> getAllPhieu() {
        List<ThongKe_Phieu> phieuList = new ArrayList<>();

        String SQL = "SELECT * FROM get_all_pn_px";  // Câu truy vấn SQL

        try (Connection conn = ConnectorHelper.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(SQL); 
             ResultSet resultSet = ps.executeQuery()) {

            while (resultSet.next()) {
                ThongKe_Phieu phieu = new ThongKe_Phieu();
                phieu.setMaPhieu(resultSet.getString("MaPhieu"));
                phieu.setNguoiTao(resultSet.getString("NguoiTao"));
                phieu.setThoiGianTao(resultSet.getDate("ThoiGianTao"));  // Giữ kiểu Date cho ThoiGianTao
                phieu.setTongTien(resultSet.getDouble("TongTien"));
                phieuList.add(phieu);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return phieuList;
    }
//public static List<Object> getChiTietPhieuByMaPhieu(String maPhieu) {
//    String sql = "SELECT MaPhieu, MaMay, SoLuong, DonGia, TongTien " +
//                 "FROM PhieuNhap WHERE MaPhieu = ? " +
//                 "UNION " +
//                 "SELECT MaPhieu, MaMay, SoLuong, DonGia, TongTien " +
//                 "FROM PhieuXuat WHERE MaPhieu = ?";
//
//    List<Object> resultList = new ArrayList<>();
//
//    try (Connection conn = ConnectorHelper.getConnection();
//         PreparedStatement ps = conn.prepareStatement(sql)) {
//
//        ps.setString(1, maPhieu);
//        ps.setString(2, maPhieu);
//
//        ResultSet rs = ps.executeQuery();
//
//        while (rs.next()) {
//            // Kiểm tra loại phiếu để quyết định tạo đối tượng ChiTietPhieuNhap hay ChiTietPhieuXuat
//            String maPhieuResult = rs.getString("MaPhieu");
//            String maMay = rs.getString("MaMay");
//            int soLuong = rs.getInt("SoLuong");
//            BigDecimal donGia = rs.getBigDecimal("DonGia");
//
//            // Kiểm tra xem dữ liệu có thuộc loại phiếu nhập hay phiếu xuất
//            if (rs.getString("TongTien") != null) {  // Nếu có cột TongTien, là phiếu nhập
//                BigDecimal thanhTien = rs.getBigDecimal("TongTien");
//                ChiTietPhieuNhap chiTietPhieuNhap = new ChiTietPhieuNhap(maPhieuResult, maMay, soLuong, donGia, thanhTien);
//                resultList.add(chiTietPhieuNhap);
//            } else {  // Nếu không có cột TongTien, là phiếu xuất
//                ChiTietPhieuXuat chiTietPhieuXuat = new ChiTietPhieuXuat(maPhieuResult, maMay, soLuong, donGia);
//                resultList.add(chiTietPhieuXuat);
//            }
//        }
//    } catch (SQLException e) {
//        e.printStackTrace();
//    }
//
//    return resultList;
//}

}
