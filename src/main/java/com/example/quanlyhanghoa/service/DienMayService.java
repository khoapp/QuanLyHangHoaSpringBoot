package com.example.quanlyhanghoa.service;

import com.example.quanlyhanghoa.dto.request.CreateDienMayRequest;
import com.example.quanlyhanghoa.dto.request.UpdateDienMayRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;

import java.util.List;

public interface DienMayService {

    HangHoaResponse create(CreateDienMayRequest request);

    List<HangHoaResponse> findAll();

    HangHoaResponse findById(String maHang);

    HangHoaResponse update(String maHang,
                           UpdateDienMayRequest request);

    void delete(String maHang);

}