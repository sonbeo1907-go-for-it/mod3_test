package com.tcomplex.model;

import java.time.LocalDate;

public class MatBang {
    private String maMB;
    private String trangThai;
    private double dienTich;
    private int tang;
    private String loaiMB;
    private double giaTien;
    private LocalDate ngayBatDau;
    private LocalDate ngayKetThuc;
    private boolean isDeleted; 
    
    public MatBang(String maMB, String trangThai, double dienTich, int tang, String loaiMB, double giaTien,
            LocalDate ngayBatDau, LocalDate ngayKetThuc, boolean isDeleted) {
        this.maMB = maMB;
        this.trangThai = trangThai;
        this.dienTich = dienTich;
        this.tang = tang;
        this.loaiMB = loaiMB;
        this.giaTien = giaTien;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.isDeleted = isDeleted;
    }

    public MatBang(String maMB, String trangThai, double dienTich, int tang, String loaiMB, double giaTien,
            LocalDate ngayBatDau, LocalDate ngayKetThuc) {
        this(maMB, trangThai, dienTich, tang, loaiMB, giaTien, ngayBatDau, ngayKetThuc, false);
    }

    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean isDeleted) { this.isDeleted = isDeleted; }
    public String getMaMB() {
        return maMB;
    }

    public void setMaMB(String maMB) {
        this.maMB = maMB;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public double getDienTich() {
        return dienTich;
    }

    public void setDienTich(double dienTich) {
        this.dienTich = dienTich;
    }

    public int getTang() {
        return tang;
    }

    public void setTang(int tang) {
        this.tang = tang;
    }

    public String getLoaiMB() {
        return loaiMB;
    }

    public void setLoaiMB(String loaiMB) {
        this.loaiMB = loaiMB;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public LocalDate getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(LocalDate ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public LocalDate getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(LocalDate ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    
}