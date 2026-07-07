package com.example.quanlyhanghoa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "SANH_SU", indexes = {
        @Index(name = "IDX_SANH_SU_NGAY_NHAP_KHO", columnList = "NGAY_NHAP_KHO")
})
public class SanhSu extends HangHoa {

    private static final double VAT_RATE = 0.10;

    @Column(name = "NHA_SAN_XUAT", nullable = false, length = 100)
    private String nhaSanXuat;

    @Column(name = "NGAY_NHAP_KHO", nullable = false)
    private LocalDate ngayNhapKho;

    // Constructor rỗng cho JPA
    public SanhSu() {
    }

    public SanhSu(String maHang,
                  String tenHang,
                  int soLuongTon,
                  double donGia,
                  String nhaSanXuat,
                  LocalDate ngayNhapKho) {

        super(maHang, tenHang, soLuongTon, donGia);

        setNhaSanXuat(nhaSanXuat);
        setNgayNhapKho(ngayNhapKho);
    }

    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public void setNhaSanXuat(String nhaSanXuat) {

        if (nhaSanXuat == null || nhaSanXuat.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà sản xuất không được để trống.");
        }

        this.nhaSanXuat = nhaSanXuat.trim();
    }

    public LocalDate getNgayNhapKho() {
        return ngayNhapKho;
    }

    public void setNgayNhapKho(LocalDate ngayNhapKho) {

        if (ngayNhapKho == null) {
            throw new IllegalArgumentException("Ngày nhập kho không được để trống.");
        }

        this.ngayNhapKho = ngayNhapKho;
    }

    @Override
    public double tinhVAT() {
        return thanhTien() * VAT_RATE;
    }

    @Override
    public String danhGia() {

        long soNgayLuuKho =
                ChronoUnit.DAYS.between(ngayNhapKho, LocalDate.now());

        if (getSoLuongTon() > 50 && soNgayLuuKho > 10) {
            return "Bán chậm";
        }

        return "Không đánh giá";
    }

}
