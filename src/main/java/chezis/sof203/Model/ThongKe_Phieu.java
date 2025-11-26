package chezis.sof203.Model;

import java.sql.Date;

/**
 *
 * @author Chezis P
 */
public class ThongKe_Phieu {

    private String maPhieu;
    private String nguoiTao;
    private Date thoiGianTao; // Đổi từ String thành Date
    private double tongTien;

    // Constructor mặc định
    public ThongKe_Phieu() {
    }

    // Constructor có tham số
    public ThongKe_Phieu(String maPhieu, String nguoiTao, Date thoiGianTao, double tongTien) {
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

    public String getNguoiTao() {
        return nguoiTao;
    }

    public void setNguoiTao(String nguoiTao) {
        this.nguoiTao = nguoiTao;
    }

    public Date getThoiGianTao() {
        return thoiGianTao;
    }

    public void setThoiGianTao(Date thoiGianTao) {
        this.thoiGianTao = thoiGianTao;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }
}
