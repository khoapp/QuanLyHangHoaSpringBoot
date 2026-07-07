package com.example.quanlyhanghoa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "THUC_PHAM")
public class ThucPham extends HangHoa {

    private static final double VAT_RATE = 0.05;

    @Column(name = "NGAY_SAN_XUAT", nullable = false)
    private LocalDate ngaySanXuat;

    @Column(name = "NGAY_HET_HAN", nullable = false)
    private LocalDate ngayHetHan;

    @Column(name = "NHA_CUNG_CAP", nullable = false, length = 100)
    private String nhaCungCap;

    // Constructor rỗng cho JPA
    public ThucPham() {
    }

    public ThucPham(String maHang,
                    String tenHang,
                    int soLuongTon,
                    double donGia,
                    LocalDate ngaySanXuat,
                    LocalDate ngayHetHan,
                    String nhaCungCap) {

        super(maHang, tenHang, soLuongTon, donGia);

        setNgaySanXuat(ngaySanXuat);
        setNgayHetHan(ngayHetHan);
        setNhaCungCap(nhaCungCap);
    }

    public LocalDate getNgaySanXuat() {
        return ngaySanXuat;
    }

    public void setNgaySanXuat(LocalDate ngaySanXuat) {

        if (ngaySanXuat == null) {
            throw new IllegalArgumentException("Ngày sản xuất không được để trống.");
        }

        if (ngayHetHan != null && ngayHetHan.isBefore(ngaySanXuat)) {
            throw new IllegalArgumentException("Ngày hết hạn phải lớn hơn hoặc bằng ngày sản xuất.");
        }

        this.ngaySanXuat = ngaySanXuat;
    }

    public LocalDate getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(LocalDate ngayHetHan) {

        if (ngayHetHan == null) {
            throw new IllegalArgumentException("Ngày hết hạn không được để trống.");
        }

        if (ngaySanXuat != null && ngayHetHan.isBefore(ngaySanXuat)) {
            throw new IllegalArgumentException("Ngày hết hạn phải lớn hơn hoặc bằng ngày sản xuất.");
        }

        this.ngayHetHan = ngayHetHan;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {

        if (nhaCungCap == null || nhaCungCap.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà cung cấp không được để trống.");
        }

        this.nhaCungCap = nhaCungCap.trim();
    }

    @Override
    public double tinhVAT() {
        return thanhTien() * VAT_RATE;
    }

    @Override
    public String danhGia() {

        if (getSoLuongTon() > 0 && LocalDate.now().isAfter(ngayHetHan)) {
            return "Khó bán";
        }

        return "Không đánh giá";
    }
}