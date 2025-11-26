/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Model;

import java.math.BigDecimal;

/**
 *
 * @author Chezis P
 */
public class MayTinh {
    // maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, oCung
    private String maMay;
    private String tenMay;
    private int soLuong;
    private BigDecimal giaTien;
    private String tenCPU;
    private String tsRam;
    private float rom;

    public MayTinh(String maMay, String tenMay, int soLuong, BigDecimal giaTien, String tenCPU, String tsRam, float rom) {
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.soLuong = soLuong;
        this.giaTien = giaTien;
        this.tenCPU = tenCPU;
        this.tsRam = tsRam;
        this.rom = rom;
    }

    public MayTinh(String maMay, String tenMay, int soLuong, BigDecimal giaTien) {
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.soLuong = soLuong;
        this.giaTien = giaTien;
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
    }

    public BigDecimal getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(BigDecimal giaTien) {
        this.giaTien = giaTien;
    }

    public String getTenCPU() {
        return tenCPU;
    }

    public void setTenCPU(String tenCPU) {
        this.tenCPU = tenCPU;
    }

    public String getTsRam() {
        return tsRam;
    }

    public void setTsRam(String tsRam) {
        this.tsRam = tsRam;
    }

    public float getRom() {
        return rom;
    }

    public void setRom(float rom) {
        this.rom = rom;
    }
    
    
    
}
