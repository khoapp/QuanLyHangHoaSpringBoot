package com.example.quanlyhanghoa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "HANG_HOA", indexes = {
        @Index(name = "IDX_HANG_HOA_TEN_HANG", columnList = "TEN_HANG")
})
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class HangHoa {

    @Id
    @Column(name = "MA_HANG", nullable = false, length = 20)
    private String maHang;

    @Column(name = "TEN_HANG", nullable = false, length = 100)
    private String tenHang;

    @Column(name = "SO_LUONG_TON", nullable = false)
    private int soLuongTon;

    @Column(name = "DON_GIA", nullable = false)
    private double donGia;

    public HangHoa() {
    }

    public HangHoa(String maHang,
                   String tenHang,
                   int soLuongTon,
                   double donGia) {

        if (maHang == null || maHang.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã hàng không được rỗng.");
        }

        if (tenHang == null || tenHang.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên hàng không được rỗng.");
        }

        if (soLuongTon < 0) {
            throw new IllegalArgumentException("Số lượng tồn phải >= 0.");
        }

        if (donGia <= 0) {
            throw new IllegalArgumentException("Đơn giá phải > 0.");
        }

        this.maHang = maHang.trim();
        this.tenHang = tenHang.trim();
        this.soLuongTon = soLuongTon;
        this.donGia = donGia;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {

        if (maHang == null || maHang.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã hàng không được rỗng.");
        }

        this.maHang = maHang.trim();
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {

        if (tenHang == null || tenHang.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên hàng không được rỗng.");
        }

        this.tenHang = tenHang.trim();
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {

        if (soLuongTon < 0) {
            throw new IllegalArgumentException("Số lượng tồn phải >= 0.");
        }

        this.soLuongTon = soLuongTon;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {

        if (donGia <= 0) {
            throw new IllegalArgumentException("Đơn giá phải > 0.");
        }

        this.donGia = donGia;
    }

    public double thanhTien() {
        return soLuongTon * donGia;
    }

    public abstract double tinhVAT();

    public abstract String danhGia();
}
