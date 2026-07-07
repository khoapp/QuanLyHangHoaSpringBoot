package com.example.quanlyhanghoa.service;

import com.example.quanlyhanghoa.dto.request.CreateSanhSuRequest;
import com.example.quanlyhanghoa.dto.request.UpdateSanhSuRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;

import java.util.List;

public interface SanhSuService {

    HangHoaResponse create(CreateSanhSuRequest request);

    List<HangHoaResponse> findAll();

    HangHoaResponse findById(String maHang);

    HangHoaResponse update(String maHang,
                           UpdateSanhSuRequest request);

    void delete(String maHang);

}