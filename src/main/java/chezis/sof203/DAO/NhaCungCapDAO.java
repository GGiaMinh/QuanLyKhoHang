/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.NhaCungCap;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Chezis P
 */

public interface NhaCungCapDAO {
    
    public static List<NhaCungCap> getAllNhaCungCap() {
        String SQL = "SELECT * FROM NhaCungCap;";
        List<NhaCungCap> nccList = new ArrayList<>();
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            while (rs.next()) {
                nccList.add(new NhaCungCap(
                        rs.getString("MaNCC"),
                        rs.getString("TenNCC"),
                        rs.getString("SDT"),
                        rs.getString("DiaChi"))
                );
            }
        } catch (SQLException ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
        return nccList;
    }

    default List getAllmaNCCDAO() {
        String SQL = "CALL GetAllMaNCC; ";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<String> maNCCList = new ArrayList<>();
            while (rs.next()) {
                maNCCList.add(rs.getString("maNCC"));
            }
            return maNCCList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    default boolean addNhaCungCapDAO(String maNCC, String tenNCC, String sdt, String diaChi) {
        String SQL = "INSERT INTO NhaCungCap (MaNCC, TenNCC, SDT, DiaChi) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setString(1, maNCC);
            pstmt.setString(2, tenNCC);
            pstmt.setString(3, sdt);
            pstmt.setString(4, diaChi);
            pstmt.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException ex) {
            AnnounceLib.announceErr("Mã nhà cung cấp bị trùng!");
        } catch (SQLException ex) {
            System.err.println("Lỗi thêm nhà cung cấp: " + ex.getMessage());
        }
        return false;
    }

    default boolean updateNhaCungCapDAO(String maNCC, String tenNCC, String sdt, String diaChi) {
        String SQL = "UPDATE NhaCungCap SET TenNCC = ?, SDT = ?, DiaChi = ? WHERE MaNCC = ?";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setString(1, tenNCC);
            pstmt.setString(2, sdt);
            pstmt.setString(3, diaChi);
            pstmt.setString(4, maNCC);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.err.println("Lỗi cập nhật nhà cung cấp: " + ex.getMessage());
        }
        return false;
    }

    //để xóa nhà cung cấp
    public static boolean deleteNhaCungCapDAO(String maNCC) {
        String SQL = "DELETE FROM NhaCungCap WHERE MaNCC = ?";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setString(1, maNCC);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Error: " + ex);
        }
        return false;
    }

    public static List searchNhaCungCap(String keyword) {
        String SQL = "SELECT * FROM NhaCungCap WHERE MaNCC LIKE ?;";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement stmt = conn.prepareStatement(SQL)) {
            System.out.println("Keyword: " + keyword);
            // Tạo list sau khi kết nối thành công để chắc chắn không dư 1 cái list trống
            List<NhaCungCap> NccList = new ArrayList<>();
            stmt.setString(1, "%" + keyword + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                NccList.add(new NhaCungCap(
                        rs.getString("MaNCC"),
                        rs.getString("TenNCC"),
                        rs.getString("SDT"),
                        rs.getString("diaChi")));
            }
            return NccList;
        } catch (SQLException e) {
            System.out.println("Err: " + e);
        }
        return null;
    }
}
