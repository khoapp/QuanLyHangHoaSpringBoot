package com.example.quanlyhanghoa.service.iml;

import com.example.quanlyhanghoa.dto.request.CreateDienMayRequest;
import com.example.quanlyhanghoa.dto.request.UpdateDienMayRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.DienMay;
import com.example.quanlyhanghoa.exception.DuplicateResourceException;
import com.example.quanlyhanghoa.exception.ResourceNotFoundException;
import com.example.quanlyhanghoa.mapper.DienMayMapper;
import com.example.quanlyhanghoa.repository.DienMayRepository;
import com.example.quanlyhanghoa.repository.HangHoaRepository;
import com.example.quanlyhanghoa.service.DienMayService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DienMayServiceImpl implements DienMayService {

    private final DienMayRepository dienMayRepository;
    private final HangHoaRepository hangHoaRepository;
    private final DienMayMapper dienMayMapper;

    public DienMayServiceImpl(DienMayRepository dienMayRepository,
                              HangHoaRepository hangHoaRepository,
                              DienMayMapper dienMayMapper) {
        this.dienMayRepository = dienMayRepository;
        this.hangHoaRepository = hangHoaRepository;
        this.dienMayMapper = dienMayMapper;
    }

    @Override
    @Transactional
    public HangHoaResponse create(CreateDienMayRequest request) {
        if (hangHoaRepository.existsByMaHang(request.getMaHang())) {
            throw new DuplicateResourceException("Ma hang da ton tai: " + request.getMaHang());
        }
        return dienMayMapper.toResponse(dienMayRepository.save(dienMayMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HangHoaResponse> findAll() {
        return dienMayRepository.findAll().stream().map(dienMayMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HangHoaResponse findById(String maHang) {
        return dienMayRepository.findById(maHang)
                .map(dienMayMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay dien may: " + maHang));
    }

    @Override
    @Transactional
    public HangHoaResponse update(String maHang, UpdateDienMayRequest request) {
        DienMay entity = dienMayRepository.findById(maHang)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay dien may: " + maHang));
        dienMayMapper.updateEntity(entity, request);
        return dienMayMapper.toResponse(dienMayRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(String maHang) {
        if (!dienMayRepository.existsById(maHang)) {
            throw new ResourceNotFoundException("Khong tim thay dien may: " + maHang);
        }
        dienMayRepository.deleteById(maHang);
    }
}
