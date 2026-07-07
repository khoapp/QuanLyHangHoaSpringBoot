package com.example.quanlyhanghoa.service.iml;

import com.example.quanlyhanghoa.dto.request.CapNhatTonKhoRequest;
import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.HangHoa;
import com.example.quanlyhanghoa.exception.BadRequestException;
import com.example.quanlyhanghoa.exception.ResourceNotFoundException;
import com.example.quanlyhanghoa.mapper.HangHoaMapper;
import com.example.quanlyhanghoa.repository.HangHoaRepository;
import com.example.quanlyhanghoa.repository.SanhSuRepository;
import com.example.quanlyhanghoa.service.HangHoaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class HangHoaServiceImpl implements HangHoaService {

    private final HangHoaRepository hangHoaRepository;
    private final SanhSuRepository sanhSuRepository;
    private final HangHoaMapper hangHoaMapper;

    public HangHoaServiceImpl(HangHoaRepository hangHoaRepository,
                              SanhSuRepository sanhSuRepository,
                              HangHoaMapper hangHoaMapper) {
        this.hangHoaRepository = hangHoaRepository;
        this.sanhSuRepository = sanhSuRepository;
        this.hangHoaMapper = hangHoaMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<HangHoaResponse> findAll() {
        return hangHoaRepository.findAll()
                .stream()
                .map(hangHoaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HangHoaResponse findById(String maHang) {
        return hangHoaRepository.findById(maHang)
                .map(hangHoaMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay hang hoa: " + maHang));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HangHoaResponse> search(String maHang, LocalDate ngayNhapKho) {
        if (maHang != null && !maHang.isBlank()) {
            return hangHoaRepository.findById(maHang.trim())
                    .stream()
                    .map(hangHoaMapper::toResponse)
                    .toList();
        }

        if (ngayNhapKho != null) {
            return sanhSuRepository.findByNgayNhapKho(ngayNhapKho)
                    .stream()
                    .map(hangHoaMapper::toResponse)
                    .toList();
        }

        return findAll();
    }

    @Override
    @Transactional
    public HangHoaResponse capNhatTonKho(String maHang, CapNhatTonKhoRequest request) {
        HangHoa hangHoa = hangHoaRepository.findByMaHangForUpdate(maHang)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay hang hoa: " + maHang));

        int soLuongMoi = hangHoa.getSoLuongTon() + request.getSoLuongThayDoi();
        if (soLuongMoi < 0) {
            throw new BadRequestException("So luong ton khong duoc am");
        }

        hangHoa.setSoLuongTon(soLuongMoi);
        return hangHoaMapper.toResponse(hangHoaRepository.save(hangHoa));
    }

    @Override
    @Transactional
    public void delete(String maHang) {
        if (!hangHoaRepository.existsById(maHang)) {
            throw new ResourceNotFoundException("Khong tim thay hang hoa: " + maHang);
        }
        hangHoaRepository.deleteById(maHang);
    }
}
