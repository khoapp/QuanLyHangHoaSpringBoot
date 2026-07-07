package com.example.quanlyhanghoa.controller;

import com.example.quanlyhanghoa.dto.request.CapNhatTonKhoRequest;
import com.example.quanlyhanghoa.dto.response.ApiResponse;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.service.HangHoaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hang-hoa")
public class HangHoaController {

    private final HangHoaService service;

    public HangHoaController(HangHoaService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<HangHoaResponse>> getAll() {
        return new ApiResponse<>(200, "OK", service.findAll());
    }

    @GetMapping("/{maHang}")
    public ApiResponse<HangHoaResponse> getById(@PathVariable String maHang) {
        return new ApiResponse<>(200, "OK", service.findById(maHang));
    }

    @GetMapping("/tim-kiem")
    public ApiResponse<List<HangHoaResponse>> search(@RequestParam(required = false) String maHang,
                                                     @RequestParam(required = false)
                                                     @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                                     LocalDate ngayNhapKho) {
        return new ApiResponse<>(200, "OK", service.search(maHang, ngayNhapKho));
    }

    @PatchMapping("/{maHang}/ton-kho")
    public ApiResponse<HangHoaResponse> capNhatTonKho(@PathVariable String maHang,
                                                      @Valid @RequestBody CapNhatTonKhoRequest request) {
        return new ApiResponse<>(200, "Cap nhat ton kho thanh cong", service.capNhatTonKho(maHang, request));
    }

    @DeleteMapping("/{maHang}")
    public ApiResponse<Void> delete(@PathVariable String maHang) {
        service.delete(maHang);
        return new ApiResponse<>(200, "Xoa thanh cong", null);
    }
}
