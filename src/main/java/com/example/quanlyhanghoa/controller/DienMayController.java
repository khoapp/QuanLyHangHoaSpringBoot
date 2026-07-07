package com.example.quanlyhanghoa.controller;

import com.example.quanlyhanghoa.dto.request.CreateDienMayRequest;
import com.example.quanlyhanghoa.dto.request.UpdateDienMayRequest;
import com.example.quanlyhanghoa.dto.response.ApiResponse;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.service.DienMayService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dien-may")
public class DienMayController {

    private final DienMayService service;

    public DienMayController(DienMayService service) {
        this.service = service;
    }

    @PostMapping
    public ApiResponse<HangHoaResponse> create(@Valid @RequestBody CreateDienMayRequest request) {
        return new ApiResponse<>(201, "Tao dien may thanh cong", service.create(request));
    }

    @GetMapping
    public ApiResponse<List<HangHoaResponse>> findAll() {
        return new ApiResponse<>(200, "OK", service.findAll());
    }

    @GetMapping("/{maHang}")
    public ApiResponse<HangHoaResponse> findById(@PathVariable String maHang) {
        return new ApiResponse<>(200, "OK", service.findById(maHang));
    }

    @PutMapping("/{maHang}")
    public ApiResponse<HangHoaResponse> update(@PathVariable String maHang,
                                               @Valid @RequestBody UpdateDienMayRequest request) {
        return new ApiResponse<>(200, "Cap nhat dien may thanh cong", service.update(maHang, request));
    }

    @DeleteMapping("/{maHang}")
    public ApiResponse<Void> delete(@PathVariable String maHang) {
        service.delete(maHang);
        return new ApiResponse<>(200, "Xoa thanh cong", null);
    }
}
