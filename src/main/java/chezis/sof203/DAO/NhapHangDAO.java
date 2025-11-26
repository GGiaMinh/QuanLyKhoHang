/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.ChiTietPhieuNhap;
import chezis.sof203.Model.MayTinh;
import java.math.BigDecimal;
import java.util.*;
import java.sql.*;
import java.sql.Date;

/**
 *
 * @author Chezis P
 */
public interface NhapHangDAO {

    default List getMayTinhData_NhapHangDAO() {
        String SQL = "SELECT maMay, tenMay, soLuong, giaTien FROM MayTinh";
        try (
                Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<MayTinh> mtList = new ArrayList<>();
            while (rs.next()) {
                mtList.add(new MayTinh(
                        rs.getString("maMay"),
                        rs.getString("tenMay"),
                        rs.getInt("soLuong"),
                        rs.getBigDecimal("giaTien")
                ));
            }
            return mtList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    default void createChiTietPhieuNhapDAO(List<ChiTietPhieuNhap> list) {
        String sql = "INSERT INTO ChiTietPhieuNhap (maPhieu, maMay, soLuong, donGia, tongTien) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConnectorHelper.getConnection(); PreparedStatement prstm = connection.prepareStatement(sql)) {

            for (ChiTietPhieuNhap ctpn : list) {
                prstm.setString(1, ctpn.getMaPhieu());
                prstm.setString(2, ctpn.getMaMay());
                prstm.setInt(3, ctpn.getSoLuong());
                prstm.setBigDecimal(4, ctpn.getDonGia());
                prstm.setBigDecimal(5, ctpn.getTongTien());
                prstm.addBatch(); // Thêm từng dòng vào batch
            }

            int[] results = prstm.executeBatch();

            System.out.println("Số lệnh SQL đã thực thi khi insert vào CTPN: " + results.length);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    default void verifyTongTienPhieuNhap(String maPhieu) {
        String sql = "{ CALL set_tt_PN_equals_sumCTPN(?) }";
        try (Connection conn = ConnectorHelper.getConnection(); CallableStatement cstm = conn.prepareCall(sql)) {

            cstm.setString(1, maPhieu);
            cstm.execute();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    default String getThoiGianTaoDAO(String maPhieu) {
        // Câu lệnh gọi hàm
        String sql = "{? = CALL get_PN_thoiGianTao(?)}";
        try (Connection conn = ConnectorHelper.getConnection(); CallableStatement cstm = conn.prepareCall(sql)) {

            // Sử dụng CallableStatement
            CallableStatement stmt = conn.prepareCall(sql);

            // Đăng ký kiểu dữ liệu trả về
            stmt.registerOutParameter(1, Types.DATE);

            stmt.setString(2, maPhieu);
            stmt.execute();

            // Lấy kết quả trả về
            Date thoiGianTao = stmt.getDate(1);

            return String.valueOf(thoiGianTao);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    default boolean createPhieuNhapDAO(String maPhieu, String nguoiTao, String maNCC, int TongTien) {
        String SQL = "INSERT INTO PhieuNhap ( maPhieu, nguoiTao, maNhaCungCap, tongTien ) VALUES ( ?, ?, ?, ? ); ";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL)) {
            prstm.setString(1, maPhieu);
            prstm.setString(2, nguoiTao);
            prstm.setString(3, maNCC);
            prstm.setInt(4, TongTien);

            prstm.executeUpdate();
            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    default List getAllNhaCungCapDAO() {
        String SQL = "SELECT CONCAT(MaNCC, ' | ', TenNCC) AS NCC FROM NhaCungCap; ";
        try (
                Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<String> nccList = new ArrayList<>();
            while (rs.next()) {
                nccList.add(rs.getString(1));
            }
            return nccList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    default String getNewMaPhieuNhapDAO() {
        String SQL = "SELECT getNewMaPhieu(); ";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            String s = "";
            while (rs.next()) {
                s = rs.getString(1);
            }
            return s;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    default List getMayTinhDAO(String s) {
        String SQL = "SELECT maMay, tenMay, soLuong, giaTien FROM MayTinh WHERE maMay LIKE ? OR tenMay LIKE ? ";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL)) {
            List<MayTinh> mtList = new ArrayList<>();
            prstm.setString(1, "%" + s + "%");
            prstm.setString(2, "%" + s + "%");
            ResultSet rs = prstm.executeQuery();
            while (rs.next()) {
                mtList.add(new MayTinh(
                        rs.getString("maMay"),
                        rs.getString("tenMay"),
                        rs.getInt("soLuong"),
                        rs.getBigDecimal("giaTien")
                ));
            }
            return mtList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
     List<Map<String, Object>> getAllPhieuNhapSortedByTongTien(boolean isAscending, BigDecimal giaTu, BigDecimal giaDen);

    List<Map<String, Object>> getAllPhieuNhapSortedByDate(boolean isAscending, Date startDate, Date endDate);
    public class NhapHangDAOImpl implements NhapHangDAO {

     public List<Map<String, Object>> getAllPhieuNhapSortedByTongTien(boolean isAscending, BigDecimal giaTu, BigDecimal giaDen) {
        String order = isAscending ? "ASC" : "DESC";
        String SQL = "SELECT ROW_NUMBER() OVER (ORDER BY tongTien " + order + ") AS STT, "
                   + "maPhieu, "
                   + "(SELECT tenNCC FROM NhaCungCap WHERE NhaCungCap.maNCC = PhieuNhap.maNhaCungCap) AS tenNCC, "
                   + "nguoiTao, "
                   + "thoiGianTao, "
                   + "tongTien "
                   + "FROM PhieuNhap "
//                   + "WHERE tongTien BETWEEN ? AND ? "
                   + "WHERE tongTien >= ? AND tongTien <= ?"
                   + "ORDER BY tongTien " + order;

        try (Connection conn = ConnectorHelper.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL)) {
            stmt.setBigDecimal(1, giaTu);
            stmt.setBigDecimal(2, giaDen);
            ResultSet rs = stmt.executeQuery();

            List<Map<String, Object>> result = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("STT", rs.getInt("STT"));
                row.put("maPhieu", rs.getString("maPhieu"));
                row.put("tenNCC", rs.getString("tenNCC"));
                row.put("nguoiTao", rs.getString("nguoiTao"));
                row.put("thoiGianTao", rs.getTimestamp("thoiGianTao"));
                row.put("tongTien", rs.getBigDecimal("tongTien"));
                result.add(row);
            }
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
         return new ArrayList<>();
    }

    public List<Map<String, Object>> getAllPhieuNhapSortedByDate(boolean isAscending, Date startDate, Date endDate) {
        String order = isAscending ? "ASC" : "DESC";
        String SQL = "SELECT ROW_NUMBER() OVER (ORDER BY thoiGianTao ASC) AS STT, "
                   + "maPhieu, "
                   + "(SELECT tenNCC FROM NhaCungCap WHERE NhaCungCap.maNCC = PhieuNhap.maNhaCungCap) AS tenNCC, "
                   + "nguoiTao, "
                   + "thoiGianTao, "
                   + "tongTien "
                   + "FROM PhieuNhap "
                   + "WHERE thoiGianTao >= ? AND thoiGianTao <= ?"
                   + "ORDER BY thoiGianTao ?";


        try (Connection conn = ConnectorHelper.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL)) {
            stmt.setDate(1, startDate);
            stmt.setDate(2, endDate);
            stmt.setString(3, order);
            ResultSet rs = stmt.executeQuery();

            List<Map<String, Object>> result = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("STT", rs.getInt("STT"));
                row.put("maPhieu", rs.getString("maPhieu"));
                row.put("tenNCC", rs.getString("tenNCC"));
                row.put("nguoiTao", rs.getString("nguoiTao"));
                row.put("thoiGianTao", rs.getTimestamp("thoiGianTao"));
                row.put("tongTien", rs.getBigDecimal("tongTien"));
                result.add(row);
            }
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}
}