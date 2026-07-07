package com.example.quanlyhanghoa.service.iml;

import com.example.quanlyhanghoa.dto.request.CreateSanhSuRequest;
import com.example.quanlyhanghoa.dto.request.UpdateSanhSuRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.SanhSu;
import com.example.quanlyhanghoa.exception.DuplicateResourceException;
import com.example.quanlyhanghoa.exception.ResourceNotFoundException;
import com.example.quanlyhanghoa.mapper.SanhSuMapper;
import com.example.quanlyhanghoa.repository.HangHoaRepository;
import com.example.quanlyhanghoa.repository.SanhSuRepository;
import com.example.quanlyhanghoa.service.SanhSuService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SanhSuServiceImpl implements SanhSuService {

    private final SanhSuRepository sanhSuRepository;
    private final HangHoaRepository hangHoaRepository;
    private final SanhSuMapper sanhSuMapper;

    public SanhSuServiceImpl(SanhSuRepository sanhSuRepository,
                             HangHoaRepository hangHoaRepository,
                             SanhSuMapper sanhSuMapper) {
        this.sanhSuRepository = sanhSuRepository;
        this.hangHoaRepository = hangHoaRepository;
        this.sanhSuMapper = sanhSuMapper;
    }

    @Override
    @Transactional
    public HangHoaResponse create(CreateSanhSuRequest request) {
        if (hangHoaRepository.existsByMaHang(request.getMaHang())) {
            throw new DuplicateResourceException("Ma hang da ton tai: " + request.getMaHang());
        }
        return sanhSuMapper.toResponse(sanhSuRepository.save(sanhSuMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HangHoaResponse> findAll() {
        return sanhSuRepository.findAll().stream().map(sanhSuMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HangHoaResponse findById(String maHang) {
        return sanhSuRepository.findById(maHang)
                .map(sanhSuMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay sanh su: " + maHang));
    }

    @Override
    @Transactional
    public HangHoaResponse update(String maHang, UpdateSanhSuRequest request) {
        SanhSu entity = sanhSuRepository.findById(maHang)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay sanh su: " + maHang));
        sanhSuMapper.updateEntity(entity, request);
        return sanhSuMapper.toResponse(sanhSuRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(String maHang) {
        if (!sanhSuRepository.existsById(maHang)) {
            throw new ResourceNotFoundException("Khong tim thay sanh su: " + maHang);
        }
        sanhSuRepository.deleteById(maHang);
    }
}
