/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.ChiTietPhieuNhap;
import chezis.sof203.Model.PhieuNhap;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Hanna
 */
public interface PhieuNhapDAO {

    public static List<PhieuNhap> getAllPhieuNhap() {
        String SQL = "SELECT maPhieu, thoiGianTao, nguoiTao, maNhaCungCap, tongTien FROM PhieuNhap;";
        List<PhieuNhap> pnList = new ArrayList<>();
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            while (rs.next()) {
                PhieuNhap pn = new PhieuNhap(
                        rs.getString("maPhieu"),
                        rs.getString("maNhaCungCap"),
                        rs.getString("nguoiTao"),
                        rs.getDate("thoiGianTao"), // Truyền vào thoiGianTao là kiểu java.sql.Date
                        rs.getDouble("tongTien")
                );
                pnList.add(pn);
//                System.out.println("Đọc được phiếu nhập: " + pn.getMaPN()); // Danh ơi mày làm dư rồi
            }
        } catch (SQLException ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        }

        System.out.println("Tổng số phiếu nhập lấy được: " + pnList.size());
        return pnList;
    }

    public static boolean deletePhieuNhap(String maPhieu) {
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
            System.err.println("Lỗi khi xóa phiếu nhập: " + ex.getMessage());
            ex.printStackTrace();
            return false;  // Trả về false nếu có lỗi
        }
    }

    public static boolean updatePhieuNhapDAO(String maPhieu, Date thoiGianTao, String nguoiTao, String maNhaCungCap, double tongTien) {
        // Cập nhật logic ở đây
        String SQL = "UPDATE PhieuNhap SET thoiGianTao = ?, nguoiTao = ?, maNhaCungCap = ?, tongTien = ? WHERE maPhieu = ?";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement stmt = conn.prepareStatement(SQL);) {

            stmt.setDate(1, thoiGianTao);
            stmt.setString(2, nguoiTao);     // Người tạo
            stmt.setString(3, maNhaCungCap); // Mã nhà cung cấp
            stmt.setDouble(4, tongTien);     // Tổng tiền
            stmt.setString(5, maPhieu);     // Mã phiếu

            // Thực thi câu lệnh SQL
            int RowsAffected = stmt.executeUpdate();
            System.out.println("Update Successfully ! Rows Affect : " + RowsAffected);
            return true;
        } catch (SQLIntegrityConstraintViolationException ex1) {
            AnnounceLib.announceWar("Không có tài khoản này !");
            return false;
        } catch (SQLSyntaxErrorException ex2) {
            AnnounceLib.announceWar("Vui lòng nhập ngày đúng !");
            return false;
        } catch (SQLException ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace();
            return false;  // Trả về false nếu có lỗi
        }
    }

    public static List<PhieuNhap> searchPhieuNhap(String searchTerm) {
        List<PhieuNhap> resultList = new ArrayList<>();

        // Câu truy vấn SQL tìm kiếm theo maPhieu, nguoiTao, maNhaCungCap
        String SQL = "SELECT * FROM PhieuNhap WHERE maPhieu LIKE ? OR nguoiTao LIKE ? OR maNhaCungCap LIKE ?";

        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement stmt = conn.prepareStatement(SQL)) {

            // Thêm ký tự "%" vào đầu và cuối chuỗi tìm kiếm
            String searchPattern = "%" + searchTerm + "%";
            stmt.setString(1, searchPattern);  // Tìm theo maPhieu
            stmt.setString(2, searchPattern);  // Tìm theo nguoiTao
            stmt.setString(3, searchPattern);  // Tìm theo maNhaCungCap

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // Lấy dữ liệu từ ResultSet và thêm vào danh sách kết quả
                PhieuNhap phieuNhap = new PhieuNhap(
                        rs.getString("maPhieu"),
                        rs.getString("maNhaCungCap"),
                        rs.getString("nguoiTao"),
                        rs.getDate("thoiGianTao"), // Truyền vào thoiGianTao là kiểu java.sql.Date
                        rs.getDouble("tongTien") // Tổng tiền
                );
                resultList.add(phieuNhap);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return resultList;
    }

    public static List<PhieuNhap> getsortPhieuNhap(String sortOption) {
        String SQL = "";

        // Xử lý SQL cho từng lựa chọn sắp xếp
        switch (sortOption.toLowerCase()) {
            case "giá thấp -> cao":  // Sắp xếp theo tổng tiền (tăng dần)
                SQL = "SELECT * FROM PhieuNhap ORDER BY tongTien ASC";
                break;
            case "giá cao -> thấp":  // Sắp xếp theo tổng tiền (giảm dần)
                SQL = "SELECT * FROM PhieuNhap ORDER BY tongTien DESC";
                break;
            default:
                SQL = "SELECT * FROM PhieuNhap";  // Nếu không có lựa chọn, lấy tất cả phiếu nhập
                break;
        }

        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {

            List<PhieuNhap> pnList = new ArrayList<>();
            while (rs.next()) {
                // Đọc dữ liệu và tạo đối tượng PhieuNhap
                pnList.add(new PhieuNhap(
                        rs.getString("maPhieu"),
                        rs.getString("maNhaCungCap"),
                        rs.getString("nguoiTao"),
                        rs.getDate("thoiGianTao"), // Truyền vào thoiGianTao là kiểu java.sql.Date
                        rs.getDouble("tongTien")
                ));
            }
            return pnList;  // Trả về danh sách các phiếu nhập đã sắp xếp
        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;  // Trả về null nếu có lỗi xảy ra
        }
    }

    public static List<PhieuNhap> getSortedPhieuNhapByDateDAO(java.sql.Date from, java.sql.Date to) {
        String SQL = "{CALL getSortedPN_byDate(?,?)}"; // Gọi Stored Procedure từ SQL Server
        List<PhieuNhap> pnList = new ArrayList<>();

        try (Connection conn = ConnectorHelper.getConnection(); CallableStatement cstm = conn.prepareCall(SQL)) {

            cstm.setDate(1, from);
            cstm.setDate(2, to);
            ResultSet rs = cstm.executeQuery();

            while (rs.next()) {
                pnList.add(new PhieuNhap(
                        rs.getString("maPhieu"),
                        rs.getString("maNhaCungCap"),
                        rs.getString("nguoiTao"),
                        rs.getDate("thoiGianTao"),
                        rs.getDouble("tongTien")
                ));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return pnList;
    }

    default ArrayList getSortedPN_ByPriceDAO(double from, double to) {
        String SQL = "SELECT maPhieu, maNhaCungCap, nguoiTao, thoiGianTao, tongTien FROM PhieuNhap WHERE tongTien >= ? AND tongTien <= ?";

        try (
                Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL);) {

            prstm.setDouble(1, from);
            prstm.setDouble(2, to);
            ResultSet rs = prstm.executeQuery();

            ArrayList<PhieuNhap> pnList = new ArrayList<>();

            while (rs.next()) {
                pnList.add(new PhieuNhap(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDate(4),
                        rs.getDouble(5)
                ));
            }
            return pnList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

}
