package com.example.quanlyhanghoa.mapper;

import com.example.quanlyhanghoa.dto.request.CreateThucPhamRequest;
import com.example.quanlyhanghoa.dto.request.UpdateThucPhamRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.ThucPham;
import org.springframework.stereotype.Component;

@Component
public class ThucPhamMapper {

    public ThucPham toEntity(CreateThucPhamRequest request) {

        ThucPham entity = new ThucPham();

        entity.setMaHang(request.getMaHang());
        entity.setTenHang(request.getTenHang());
        entity.setSoLuongTon(request.getSoLuongTon());
        entity.setDonGia(request.getDonGia());

        entity.setNgaySanXuat(request.getNgaySanXuat());
        entity.setNgayHetHan(request.getNgayHetHan());
        entity.setNhaCungCap(request.getNhaCungCap());

        return entity;
    }

    public void updateEntity(ThucPham entity,
                             UpdateThucPhamRequest request) {

        entity.setTenHang(request.getTenHang());
        entity.setSoLuongTon(request.getSoLuongTon());
        entity.setDonGia(request.getDonGia());

        entity.setNgaySanXuat(request.getNgaySanXuat());
        entity.setNgayHetHan(request.getNgayHetHan());
        entity.setNhaCungCap(request.getNhaCungCap());
    }

    public HangHoaResponse toResponse(ThucPham entity) {

        HangHoaResponse response = new HangHoaResponse();

        response.setMaHang(entity.getMaHang());
        response.setTenHang(entity.getTenHang());

        response.setLoaiHang("THUC_PHAM");

        response.setSoLuongTon(entity.getSoLuongTon());
        response.setDonGia(entity.getDonGia());

        response.setVat(entity.tinhVAT());
        response.setDanhGia(entity.danhGia());

        response.setNgaySanXuat(entity.getNgaySanXuat().toString());
        response.setNgayHetHan(entity.getNgayHetHan().toString());

        response.setNhaCungCap(entity.getNhaCungCap());

        return response;
    }

}
