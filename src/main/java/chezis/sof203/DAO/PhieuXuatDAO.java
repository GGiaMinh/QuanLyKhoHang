/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.PhieuXuat;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Chezis P
 */
public interface PhieuXuatDAO {

    default List<PhieuXuat> getAllPhieuXuatDAO() {
        String SQL = "SELECT * FROM PhieuXuat;";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {

            List<PhieuXuat> pxList = new ArrayList<>();

            while (rs.next()) {
                // Lấy dữ liệu từ ResultSet
                String maPhieu = rs.getString(1);
                java.sql.Date thoiGianTao = rs.getDate(2);
                String nguoiTao = rs.getString(3);

                // Lấy thời gian tạo từ ResultSet (sử dụng getDate cho cột kiểu DATE)
                // Lấy tổng tiền
                double tongTien = rs.getDouble(4);

                // Tạo đối tượng PhieuXuat
                pxList.add(new PhieuXuat(maPhieu, nguoiTao, thoiGianTao, tongTien));
            }

            return pxList; // Trả về danh sách phiếu xuất
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public static boolean deletePhieuXuat(String maPhieu) {
        // Câu lệnh SQL để xóa phiếu nhập theo mã phiếu
        String sql = "DELETE FROM PhieuNhap WHERE maPhieu = ?";

        // Sử dụng try-with-resources để tự động đóng kết nối và PreparedStatement
        try (Connection conn = ConnectorHelper.getConnection(); // Giả sử ConnectorHelper là lớp giúp lấy kết nối CSDL
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Gán giá trị cho tham số trong câu lệnh SQL
            stmt.setString(1, maPhieu);

            // Thực hiện câu lệnh UPDATE và kiểm tra số dòng bị ảnh hưởng
            int rowsAffected = stmt.executeUpdate();

            // Trả về true nếu xóa thành công, ngược lại trả về false
            return rowsAffected > 0;
        } catch (SQLException ex) {
            // In ra lỗi nếu có lỗi trong quá trình xóa
            System.err.println("Lỗi khi xóa phiếu xuất: " + ex.getMessage());
            ex.printStackTrace();
            return false;  // Trả về false nếu có lỗi
        }
    }

    public static boolean updatePhieuXuatDAO(String maPhieu, Date thoiGianTao, String nguoiTao, double tongTien) {
        // Câu lệnh SQL để cập nhật phiếu xuất
        String SQL = "UPDATE PhieuXuat SET thoiGianTao = ?, nguoiTao = ?, tongTien = ? WHERE maPhieu = ?";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement stmt = conn.prepareStatement(SQL)) {

            stmt.setDate(1, thoiGianTao);   // Ngày tạo
            stmt.setString(2, nguoiTao);   // Người tạo
            stmt.setDouble(3, tongTien);   // Tổng tiền
            stmt.setString(4, maPhieu);    // Mã phiếu

            // Thực thi câu lệnh SQL
            int RowsAffected = stmt.executeUpdate();
            System.out.println("Update Successfully! Rows Affected: " + RowsAffected);
            return true;  // Trả về true nếu cập nhật thành công
        } catch (SQLIntegrityConstraintViolationException ex1) {
            AnnounceLib.announceWar("Không có tài khoản này!");
            return false;
        } catch (SQLSyntaxErrorException ex2) {
            AnnounceLib.announceWar("Vui lòng nhập ngày đúng!");
            return false;
        } catch (SQLException ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace();
            return false;  // Trả về false nếu có lỗi
        }
    }

    public static List<PhieuXuat> searchPhieuXuat(String searchTerm) {
        List<PhieuXuat> resultList = new ArrayList<>();

        String SQL = "SELECT * FROM PhieuXuat WHERE maPhieu LIKE ? OR nguoiTao LIKE ?";

        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement stmt = conn.prepareStatement(SQL)) {

            // Thêm ký tự "%" vào đầu và cuối chuỗi tìm kiếm
            String searchPattern = "%" + searchTerm + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // Lấy dữ liệu từ ResultSet và thêm vào danh sách kết quả
                PhieuXuat phieuXuat = new PhieuXuat(
                        rs.getString("maPhieu"),
                        rs.getString("nguoiTao"),
                        rs.getDate("thoiGianTao"),
                        rs.getDouble("tongTien")
                );
                resultList.add(phieuXuat);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return resultList;
    }

    public static List<PhieuXuat> getSortPhieuXuat(String sortOption) {
        String SQL = "";

        // Xử lý SQL cho từng lựa chọn sắp xếp
        switch (sortOption) {
            case "Giá thấp -> cao":  // Sắp xếp theo tổng tiền (tăng dần)
                SQL = "SELECT * FROM PhieuXuat ORDER BY tongTien ASC";
                break;
            case "Giá cao -> thấp":  // Sắp xếp theo tổng tiền (giảm dần)
                SQL = "SELECT * FROM PhieuXuat ORDER BY tongTien DESC";
                break;
            default:
                SQL = "SELECT * FROM PhieuXuat";  // Nếu không có lựa chọn, lấy tất cả phiếu xuất
                break;
        }

        try (
                Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<PhieuXuat> pxList = new ArrayList<>();
            while (rs.next()) {
                pxList.add(new PhieuXuat(
                        rs.getString("maPhieu"),
                        rs.getString("nguoiTao"),
                        rs.getDate("thoiGianTao"),
                        rs.getDouble("tongTien")
                ));
            }
            return pxList;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    default ArrayList getSortedPhieuXuatByDateDAO(java.sql.Date from, java.sql.Date to) {
        String SQL = "{CALL getSortedPX_byDate(?, ?)}";

        try (
                Connection conn = ConnectorHelper.getConnection(); CallableStatement cstm = conn.prepareCall(SQL);) {
            cstm.setDate(1, from);
            cstm.setDate(2, to);
            ResultSet rs = cstm.executeQuery();
            ArrayList<PhieuXuat> pxList = new ArrayList<>();
            while (rs.next()) {
                pxList.add(new PhieuXuat(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDate(3),
                        rs.getDouble(4)
                ));
            }
            return pxList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    default ArrayList getSortedPhieuXuatByPriceDAO(double from, double to) {
        String SQL = "{CALL getSortedPX_byPrice(?, ?)}";

        try (
                Connection conn = ConnectorHelper.getConnection(); CallableStatement cstm = conn.prepareCall(SQL);) {
            cstm.setDouble(1, from);
            cstm.setDouble(2, to);
            ResultSet rs = cstm.executeQuery();
            ArrayList<PhieuXuat> pxList = new ArrayList<>();
            while (rs.next()) {
                pxList.add(new PhieuXuat(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDate(3),
                        rs.getDouble(4)
                ));
            }
            return pxList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

}
