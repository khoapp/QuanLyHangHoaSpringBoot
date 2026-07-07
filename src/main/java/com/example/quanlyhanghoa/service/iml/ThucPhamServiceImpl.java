package com.example.quanlyhanghoa.service.iml;

import com.example.quanlyhanghoa.dto.request.CreateThucPhamRequest;
import com.example.quanlyhanghoa.dto.request.UpdateThucPhamRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.ThucPham;
import com.example.quanlyhanghoa.exception.DuplicateResourceException;
import com.example.quanlyhanghoa.exception.ResourceNotFoundException;
import com.example.quanlyhanghoa.mapper.ThucPhamMapper;
import com.example.quanlyhanghoa.repository.HangHoaRepository;
import com.example.quanlyhanghoa.repository.ThucPhamRepository;
import com.example.quanlyhanghoa.service.ThucPhamService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ThucPhamServiceImpl implements ThucPhamService {

    private final ThucPhamRepository thucPhamRepository;
    private final HangHoaRepository hangHoaRepository;
    private final ThucPhamMapper thucPhamMapper;

    public ThucPhamServiceImpl(ThucPhamRepository thucPhamRepository,
                               HangHoaRepository hangHoaRepository,
                               ThucPhamMapper thucPhamMapper) {
        this.thucPhamRepository = thucPhamRepository;
        this.hangHoaRepository = hangHoaRepository;
        this.thucPhamMapper = thucPhamMapper;
    }

    @Override
    @Transactional
    public HangHoaResponse create(CreateThucPhamRequest request) {
        if (hangHoaRepository.existsByMaHang(request.getMaHang())) {
            throw new DuplicateResourceException("Ma hang da ton tai: " + request.getMaHang());
        }
        return thucPhamMapper.toResponse(thucPhamRepository.save(thucPhamMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HangHoaResponse> findAll() {
        return thucPhamRepository.findAll().stream().map(thucPhamMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HangHoaResponse findById(String maHang) {
        return thucPhamRepository.findById(maHang)
                .map(thucPhamMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay thuc pham: " + maHang));
    }

    @Override
    @Transactional
    public HangHoaResponse update(String maHang, UpdateThucPhamRequest request) {
        ThucPham entity = thucPhamRepository.findById(maHang)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay thuc pham: " + maHang));
        thucPhamMapper.updateEntity(entity, request);
        return thucPhamMapper.toResponse(thucPhamRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(String maHang) {
        if (!thucPhamRepository.existsById(maHang)) {
            throw new ResourceNotFoundException("Khong tim thay thuc pham: " + maHang);
        }
        thucPhamRepository.deleteById(maHang);
    }
}
