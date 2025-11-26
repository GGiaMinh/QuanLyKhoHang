/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chezis.sof203.DAO;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.Conn.ConnectorHelper;
import chezis.sof203.Model.MayTinh;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Chezis P
 */
public interface KhoHangDAO {

    default List<MayTinh> getMayTinhData() {
        String SQL = "SELECT maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, oCung FROM MayTinh";
        try (
                Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<MayTinh> mtList = new ArrayList<>();
            while (rs.next()) {
                mtList.add(new MayTinh(
                        rs.getString("maMay"),
                        rs.getString("tenMay"),
                        rs.getInt("soLuong"),
                        rs.getBigDecimal("giaTien"),
                        rs.getString("tenCPU"),
                        rs.getString("tsRam"),
                        rs.getFloat("oCung")));
            }
            return mtList;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    default int getMaxMaMay(String maMay) {
        String SQL = "SELECT getMaxMaMay(?) as num";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL)) {
            prstm.setString(1, maMay);
            ResultSet rs = prstm.executeQuery();
            int maxMaMay = 0;
            while (rs.next()) {
                maxMaMay = rs.getInt("num");
            }
            return maxMaMay;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return -1;
    }

    default ArrayList getSearchMayTinh(String keyword) {
        String SQL = "SELECT * FROM MayTinh WHERE maMay LIKE ? OR tenMay LIKE ?; ";
        try (Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL)) {
            String keywords = "%" + keyword + "%";
            prstm.setString(1, keywords);
            prstm.setString(2, keywords);
            ResultSet rs = prstm.executeQuery();
            
            ArrayList<MayTinh> mtList = new ArrayList<>();
            int countMayTinh = 0;
            
            while (rs.next()) {
                ++countMayTinh;
                mtList.add(new MayTinh(
                        rs.getString("maMay"),
                        rs.getString("tenMay"),
                        rs.getInt("soLuong"),
                        rs.getBigDecimal("giaTien"),
                        rs.getString("tenCPU"),
                        rs.getString("tsRam"),
                        rs.getFloat("oCung")));
            }
            
            if ( countMayTinh == 0 ) {
                AnnounceLib.announceWar("Không tìm được máy nào với mã " + keyword + " !");
                return null;
            } 
            
            AnnounceLib.announceInfo("Tìm được " + countMayTinh + " máy tính với mã " + keyword);
            
            return mtList;
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        return null;
    }

    default List<MayTinh> getSortMayTinh(String sortOption) {
        String SQL = "";

        // Xử lý SQL cho từng lựa chọn sắp xếp
        switch (sortOption) {
            case "A-Z":
                SQL = "SELECT * FROM MayTinh ORDER BY tenMay ASC";
                break;
            case "Z-A":
                SQL = "SELECT * FROM MayTinh ORDER BY tenMay DESC";
                break;
            case "Giá Tăng Dần":
                SQL = "SELECT * FROM MayTinh ORDER BY giaTien ASC";
                break;
            case "Giá Giảm Dần":
                SQL = "SELECT * FROM MayTinh ORDER BY giaTien DESC";
                break;
            default:
                SQL = "SELECT * FROM MayTinh";
                break;
        }

        try (
                Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<MayTinh> mtList = new ArrayList<>();
            while (rs.next()) {
                mtList.add(new MayTinh(
                        rs.getString("maMay"),
                        rs.getString("tenMay"),
                        rs.getInt("soLuong"),
                        rs.getBigDecimal("giaTien"),
                        rs.getString("tenCPU"),
                        rs.getString("tsRam"),
                        rs.getFloat("oCung"))
                );
            }
            return mtList;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    default List getAllmaMayDAO() {
        String SQL = "CALL GetAllMaMay; ";
        try (Connection conn = ConnectorHelper.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(SQL)) {
            List<String> maMayList = new ArrayList<>();

            while (rs.next()) {
                maMayList.add(rs.getString("maMay"));
            }

            return maMayList;

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    default boolean addMayTinhDAO(String maMay, String tenMay, int soLuong, BigDecimal giaTien, String tenCPU, String tsRam, float oCung) {

        String SQL = "INSERT INTO MayTinh(maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, oCung) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (
                Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL);) {
            prstm.setString(1, maMay);
            prstm.setString(2, tenMay);
            prstm.setInt(3, soLuong);
            prstm.setBigDecimal(4, giaTien);
            prstm.setString(5, tenCPU);
            prstm.setString(6, tsRam);
            prstm.setFloat(7, oCung);
            prstm.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException ex1) {
            AnnounceLib.announceErr("Mã máy này đã bị trùng !");
            return false;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    default boolean updateMayTinhDAO(String maMay, String tenMay, int soLuong, BigDecimal giaTien, String tenCPU, String tsRam, float oCung) {

        String SQL = "UPDATE MayTinh SET tenMay = ?, soLuong = ?, giaTien = ?, tenCPU = ?, tsRam = ?, oCung = ? WHERE maMay = ?";
        try (
                Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL);) {
            prstm.setString(7, maMay);
            prstm.setString(1, tenMay);
            prstm.setInt(2, soLuong);
            prstm.setBigDecimal(3, giaTien);
            prstm.setString(4, tenCPU);
            prstm.setString(5, tsRam);
            prstm.setFloat(6, oCung);
            prstm.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException ex1) {
            AnnounceLib.announceErr("Mã máy này đã bị trùng !");
            return false;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    default boolean deleteMayTinhDAO(String maMay) {

        String SQL = "DELETE FROM MayTinh WHERE maMay = ?";
        try (
                Connection conn = ConnectorHelper.getConnection(); PreparedStatement prstm = conn.prepareStatement(SQL);) {
            prstm.setString(1, maMay);
            prstm.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException ex) {
            AnnounceLib.announceErr("Máy tính này đang được sử dụng ở bảng khác !");
            return false;
        } catch (SQLException e1) {
            e1.printStackTrace();
            return false;
        }
    }

}
