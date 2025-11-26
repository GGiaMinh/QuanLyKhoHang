package chezis.sof203.Model;

import java.math.BigDecimal;

public class ChiTietPhieuXuat {

    private String maPhieu;      // Mã phiếu xuất
    private String maMay;        // Mã máy
    private String tenMay;       // Tên máy (có thể thêm tùy ý)
    private int soLuong;         // Số lượng
    private BigDecimal donGia;   // Đơn giá
    private BigDecimal tongTien; // Tổng tiền (được tính từ donGia và soLuong)

    // Constructor với 5 tham số (bao gồm maPhieu, maMay, soLuong, donGia và tongTien)
    public ChiTietPhieuXuat(String maPhieu, String maMay, int soLuong, BigDecimal donGia, BigDecimal tongTien) {
        this.maPhieu = maPhieu;
        this.maMay = maMay;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tongTien = tongTien;
    }

    // Constructor nếu chỉ cần thông tin về mã phiếu, mã máy, số lượng và đơn giá (tổng tiền sẽ được tính tự động)
    public ChiTietPhieuXuat(String maMay, String tenMay, int soLuong, BigDecimal donGia) {
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }
    
    

    // Getter và Setter cho các thuộc tính
    public String getMaPhieu() {
        return maPhieu;
    }

    public void setMaPhieu(String maPhieu) {
        this.maPhieu = maPhieu;
    }

    public String getMaMay() {
        return maMay;
    }

    public void setMaMay(String maMay) {
        this.maMay = maMay;
    }

    public String getTenMay() {
        return tenMay;
    }

    public void setTenMay(String tenMay) {
        this.tenMay = tenMay;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
        tinhTongTien();  // Cập nhật lại tổng tiền mỗi khi số lượng thay đổi
    }

    public BigDecimal getDonGia() {
        return donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
        tinhTongTien();  // Cập nhật lại tổng tiền mỗi khi đơn giá thay đổi
    }

    public BigDecimal getTongTien() {
        return tongTien;
    }

    public void setTongTien(BigDecimal tongTien) {
        this.tongTien = tongTien;
    }
    
    // Phương thức để tính tổng tiền (nếu cần thiết)
    public void tinhTongTien() {
        this.tongTien = this.donGia.multiply(new BigDecimal(soLuong));
    }
}
