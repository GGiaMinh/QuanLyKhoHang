package chezis.sof203.Model;

import java.math.BigDecimal;

/**
 *
 * @author Chezis P
 */
public class ChiTietPhieuNhap {
    private String maPhieu;
    private String maMay;
    private String tenMay;
    private int soLuong;
    private BigDecimal donGia;
    private BigDecimal tongTien;

    // Constructor với maPhieu
    public ChiTietPhieuNhap(String maPhieu, String maMay, String tenMay, int soLuong, BigDecimal donGia, BigDecimal tongTien) {
        this.maPhieu = maPhieu;
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tongTien = tongTien;
    }

    // Constructor không có maPhieu
    public ChiTietPhieuNhap(String maMay, String tenMay, int soLuong, BigDecimal donGia, BigDecimal tongTien) {
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tongTien = tongTien;
    }

    // Getter và Setter (có thể giữ nguyên)
    public void setMaPhieu(String maPhieu) {
        this.maPhieu = maPhieu;
    }

    public void setMaMay(String maMay) {
        this.maMay = maMay;
    }

    public void setTenMay(String tenMay) {
        this.tenMay = tenMay;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
    }

    public void setTongTien(BigDecimal tongTien) {
        this.tongTien = tongTien;
    }
  

    public String getMaPhieu() {
        return maPhieu;
    }

    public String getMaMay() {
        return maMay;
    }

    public String getTenMay() {
        return tenMay;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public BigDecimal getDonGia() {
        return donGia;
    }

    public BigDecimal getTongTien() {
        return tongTien;
    }}