package com.example.quanlyhanghoa.mapper;

import com.example.quanlyhanghoa.dto.request.CreateDienMayRequest;
import com.example.quanlyhanghoa.dto.request.UpdateDienMayRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.DienMay;
import org.springframework.stereotype.Component;

@Component
public class DienMayMapper {

    public DienMay toEntity(CreateDienMayRequest request) {

        DienMay entity = new DienMay();

        entity.setMaHang(request.getMaHang());
        entity.setTenHang(request.getTenHang());
        entity.setSoLuongTon(request.getSoLuongTon());
        entity.setDonGia(request.getDonGia());

        entity.setThoiGianBaoHanh(request.getThoiGianBaoHanh());
        entity.setCongSuat(request.getCongSuat());

        return entity;
    }

    public void updateEntity(DienMay entity,
                             UpdateDienMayRequest request) {

        entity.setTenHang(request.getTenHang());
        entity.setSoLuongTon(request.getSoLuongTon());
        entity.setDonGia(request.getDonGia());

        entity.setThoiGianBaoHanh(request.getThoiGianBaoHanh());
        entity.setCongSuat(request.getCongSuat());
    }

    public HangHoaResponse toResponse(DienMay entity) {

        HangHoaResponse response = new HangHoaResponse();

        response.setMaHang(entity.getMaHang());
        response.setTenHang(entity.getTenHang());

        response.setLoaiHang("DIEN_MAY");

        response.setSoLuongTon(entity.getSoLuongTon());
        response.setDonGia(entity.getDonGia());

        response.setVat(entity.tinhVAT());
        response.setDanhGia(entity.danhGia());

        response.setThoiGianBaoHanh(entity.getThoiGianBaoHanh());
        response.setCongSuat(entity.getCongSuat());

        return response;
    }

}
