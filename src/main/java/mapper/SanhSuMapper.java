package com.example.quanlyhanghoa.mapper;

import com.example.quanlyhanghoa.dto.request.CreateSanhSuRequest;
import com.example.quanlyhanghoa.dto.request.UpdateSanhSuRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.SanhSu;
import org.springframework.stereotype.Component;

@Component
public class SanhSuMapper {

    public SanhSu toEntity(CreateSanhSuRequest request) {

        SanhSu entity = new SanhSu();

        entity.setMaHang(request.getMaHang());
        entity.setTenHang(request.getTenHang());
        entity.setSoLuongTon(request.getSoLuongTon());
        entity.setDonGia(request.getDonGia());

        entity.setNhaSanXuat(request.getNhaSanXuat());
        entity.setNgayNhapKho(request.getNgayNhapKho());

        return entity;
    }

    public void updateEntity(SanhSu entity,
                             UpdateSanhSuRequest request) {

        entity.setTenHang(request.getTenHang());
        entity.setSoLuongTon(request.getSoLuongTon());
        entity.setDonGia(request.getDonGia());

        entity.setNhaSanXuat(request.getNhaSanXuat());
        entity.setNgayNhapKho(request.getNgayNhapKho());
    }

    public HangHoaResponse toResponse(SanhSu entity) {

        HangHoaResponse response = new HangHoaResponse();

        response.setMaHang(entity.getMaHang());
        response.setTenHang(entity.getTenHang());

        response.setLoaiHang("SANH_SU");

        response.setSoLuongTon(entity.getSoLuongTon());
        response.setDonGia(entity.getDonGia());

        response.setVat(entity.tinhVAT());
        response.setDanhGia(entity.danhGia());

        response.setNhaSanXuat(entity.getNhaSanXuat());
        response.setNgayNhapKho(entity.getNgayNhapKho().toString());

        return response;
    }

}
