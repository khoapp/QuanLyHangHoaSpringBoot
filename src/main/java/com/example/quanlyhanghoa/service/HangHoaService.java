package com.example.quanlyhanghoa.service;

import com.example.quanlyhanghoa.dto.request.CapNhatTonKhoRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;

import java.time.LocalDate;
import java.util.List;

public interface HangHoaService {

    List<HangHoaResponse> findAll();

    HangHoaResponse findById(String maHang);

    List<HangHoaResponse> search(String maHang, LocalDate ngayNhapKho);

    HangHoaResponse capNhatTonKho(String maHang, CapNhatTonKhoRequest request);

    void delete(String maHang);
}
