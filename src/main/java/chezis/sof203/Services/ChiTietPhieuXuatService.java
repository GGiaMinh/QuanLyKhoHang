/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.DAO.ChiTietPhieuXuatDAO;
import chezis.sof203.Model.ChiTietPhieuXuat;
import java.util.List;

/**
 *
 * @author Hanna
 */
public class ChiTietPhieuXuatService implements ChiTietPhieuXuatDAO {
    public List<ChiTietPhieuXuat> getChiTietPhieuXuatByMaPX(String maPX) {
        // Gọi phương thức tĩnh từ DAO
        return ChiTietPhieuXuatDAO.getCTPXByMaPX(maPX);
    }
}

