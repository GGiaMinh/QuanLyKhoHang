///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package chezis.sof203.Services;
//

import chezis.sof203.DAO.ChiTietPhieuNhapDAO;
import chezis.sof203.Model.ChiTietPhieuNhap;
import java.util.*;

///**
// *
// * @author Hanna
// */
public class ChiTietPhieuNhapService implements ChiTietPhieuNhapDAO {

    public List<ChiTietPhieuNhap> getChiTietPhieuNhapByMaPN(String maPN) {
        return ChiTietPhieuNhapDAO.getCTPNByMaPN(maPN);
    }
}
