/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Model;

import java.sql.Date;


/**
 *
 * @author nguyenhau
 */
public class PhieuNhap  {
    private String maPN;
    private String nhaCC;
    private String nguoiTao;
    private Date ngayTao;
    private double tongTien;
    
    public PhieuNhap(String maPN, String nhaCC, String nguoiTao, Date ngayTao, double tongTien) {
        this.maPN = maPN;
        this.nhaCC = nhaCC;
        this.nguoiTao = nguoiTao;
        this.ngayTao = ngayTao;
        this.tongTien = tongTien;
    }
    
    public String getMaPN() {
        return maPN;
    }

    public void setMaPN(String maPN) {
        this.maPN = maPN;
    }

    public String getNhaCC() {
        return nhaCC;
    }

    public void setNhaCC(String nhaCC) {
        this.nhaCC = nhaCC;
    }

    public String getNguoiTao() {
        return nguoiTao;
    }

    public void setNguoiTao(String nguoiTao) {
        this.nguoiTao = nguoiTao;
    }

    public Date getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Date ngayTao) {
        this.ngayTao = ngayTao;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }
    
}
