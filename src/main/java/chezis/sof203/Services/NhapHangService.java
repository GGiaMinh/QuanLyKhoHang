/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.NhapHangDAO;
import chezis.sof203.Model.MayTinh;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Chezis P
 */
public class NhapHangService implements NhapHangDAO {
    
    public List getAllNhapHang() {
        return getMayTinhData_NhapHangDAO();
    }
    
    public List getAllMayTinh(String s) {
        return getMayTinhDAO(s);
    }
    
    public String getNewMaPhieu() {
        return getNewMaPhieuNhapDAO();
    }
    
    public List getAllNhaCungCap() {
        return getAllNhaCungCapDAO();
    }
    
    public boolean createPhieuNhap(String maPhieu, String nguoiTao, String maNCC, int TongTien) {
        return createPhieuNhapDAO(maPhieu, nguoiTao, maNCC, TongTien);
    }
    
    public boolean checkAddItemData(int soLuong, MayTinh mt) {
        
        if ( soLuong > mt.getSoLuong() ) {
            AnnounceLib.announceErr("Bạn phải nhập số lượng nhỏ hơn !");
        return false;
    }
                
    return true;
}
    
    
    
    private NhapHangDAO nhapHangDAO = new NhapHangDAOImpl();

    public List<Map<String, Object>> getAllPhieuNhapSortedByTongTien(boolean isAscending, BigDecimal giaTu, BigDecimal giaDen) {
        return nhapHangDAO.getAllPhieuNhapSortedByTongTien(isAscending, giaTu, giaDen);
    }

    public List<Map<String, Object>> getAllPhieuNhapSortedByDate(boolean isAscending, Date startDate, Date endDate) {
        return nhapHangDAO.getAllPhieuNhapSortedByDate(isAscending, startDate, endDate);
    }
}
