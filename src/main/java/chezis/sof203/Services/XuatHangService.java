/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.XuatHangDAO;
import chezis.sof203.Model.ChiTietPhieuXuat;
import chezis.sof203.Model.MayTinh;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Chezis P
 */
public class XuatHangService implements XuatHangDAO {

    public boolean checkAddItemData(int soLuong, MayTinh mt) {

        if (soLuong > mt.getSoLuong()) {
            AnnounceLib.announceErr("Bạn phải nhập số lượng nhỏ hơn !");
            return false;
        }

        return true;
    }

    public String getMaxMaPhieu() {
        return XuatHangDAO.getMaxMaPhieuXuat();
    }

    public boolean createPhieuXuat(String maPhieuXuat, String nguoiTao, BigDecimal tongTien, List<ChiTietPhieuXuat> chiTietList) {
        return XuatHangDAO.createPhieuXuat(maPhieuXuat, nguoiTao, tongTien, chiTietList);
    }

}
