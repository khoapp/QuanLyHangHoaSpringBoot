package com.example.quanlyhanghoa.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateDienMayRequest {

    @NotBlank(message = "Mã hàng không được để trống")
    private String maHang;

    @NotBlank(message = "Tên hàng không được để trống")
    private String tenHang;

    @NotNull(message = "Số lượng tồn không được để trống")
    @Min(value = 0, message = "Số lượng tồn phải >= 0")
    private Integer soLuongTon;

    @NotNull(message = "Đơn giá không được để trống")
    @Min(value = 1, message = "Đơn giá phải > 0")
    private Double donGia;

    @NotNull(message = "Thời gian bảo hành không được để trống")
    @Min(value = 1, message = "Thời gian bảo hành phải > 0")
    private Integer thoiGianBaoHanh;

    @NotNull(message = "Công suất không được để trống")
    @Min(value = 1, message = "Công suất phải > 0")
    private Double congSuat;

    public CreateDienMayRequest() {
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public Integer getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(Integer soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public Double getDonGia() {
        return donGia;
    }

    public void setDonGia(Double donGia) {
        this.donGia = donGia;
    }

    public Integer getThoiGianBaoHanh() {
        return thoiGianBaoHanh;
    }

    public void setThoiGianBaoHanh(Integer thoiGianBaoHanh) {
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public Double getCongSuat() {
        return congSuat;
    }

    public void setCongSuat(Double congSuat) {
        this.congSuat = congSuat;
    }
}