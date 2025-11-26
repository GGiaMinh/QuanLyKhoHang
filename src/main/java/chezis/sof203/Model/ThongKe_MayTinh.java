/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Model;

/**
 *
 * @author Chezis P
 */
public class ThongKe_MayTinh {
    private int stt;
    private String maMay;
    private String tenMay;
    private int soLanNhap;
    private int soLanXuat;

    public ThongKe_MayTinh(int stt, String maMay, String tenMay, int soLanNhap, int soLanXuat) {
        this.stt = stt;
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.soLanNhap = soLanNhap;
        this.soLanXuat = soLanXuat;
    }

    public ThongKe_MayTinh() {
    }

    public int getStt() {
        return stt;
    }

    public void setStt(int stt) {
        this.stt = stt;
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

    public int getSoLanNhap() {
        return soLanNhap;
    }

    public void setSoLanNhap(int soLanNhap) {
        this.soLanNhap = soLanNhap;
    }

    public int getSoLanXuat() {
        return soLanXuat;
    }

    public void setSoLanXuat(int soLanXuat) {
        this.soLanXuat = soLanXuat;
    }
}
