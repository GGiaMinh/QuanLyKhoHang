/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Model;

import java.sql.Date;

/**
 *
 * @author Chezis P
 */
public class PhieuXuat {

    private String maPhieu;
    private Date thoiGianTao;
    private String nguoiTao;
    private double tongTien;

    public PhieuXuat(String maPhieu, String nguoiTao, Date thoiGianTao, double tongTien) {
        this.maPhieu = maPhieu;
        this.nguoiTao = nguoiTao;
        this.thoiGianTao = thoiGianTao;
        this.tongTien = tongTien;
    }

    public String getMaPhieu() {
        return maPhieu;
    }

    public void setMaPhieu(String maPhieu) {
        this.maPhieu = maPhieu;
    }

    public Date getThoiGianTao() {
        return thoiGianTao;
    }

    public void setThoiGianTao(Date thoiGianTao) {
        this.thoiGianTao = thoiGianTao;
    }

    public String getNguoiTao() {
        return nguoiTao;
    }

    public void setNguoiTao(String nguoiTao) {
        this.nguoiTao = nguoiTao;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }

}
