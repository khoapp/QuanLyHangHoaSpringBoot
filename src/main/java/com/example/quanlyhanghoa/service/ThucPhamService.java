package com.example.quanlyhanghoa.service;

import com.example.quanlyhanghoa.dto.request.CreateThucPhamRequest;
import com.example.quanlyhanghoa.dto.request.UpdateThucPhamRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;

import java.util.List;

public interface ThucPhamService {

    HangHoaResponse create(CreateThucPhamRequest request);

    List<HangHoaResponse> findAll();

    HangHoaResponse findById(String maHang);

    HangHoaResponse update(String maHang,
                           UpdateThucPhamRequest request);

    void delete(String maHang);

}