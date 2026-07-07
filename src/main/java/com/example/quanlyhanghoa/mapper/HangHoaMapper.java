package com.example.quanlyhanghoa.mapper;

import com.example.quanlyhanghoa.dto.response.HangHoaResponse;
import com.example.quanlyhanghoa.entity.DienMay;
import com.example.quanlyhanghoa.entity.HangHoa;
import com.example.quanlyhanghoa.entity.SanhSu;
import com.example.quanlyhanghoa.entity.ThucPham;
import org.springframework.stereotype.Component;

@Component
public class HangHoaMapper {

    public HangHoaResponse toResponse(HangHoa entity) {
        HangHoaResponse response = new HangHoaResponse();
        response.setMaHang(entity.getMaHang());
        response.setTenHang(entity.getTenHang());
        response.setSoLuongTon(entity.getSoLuongTon());
        response.setDonGia(entity.getDonGia());
        response.setVat(entity.tinhVAT());
        response.setDanhGia(entity.danhGia());

        if (entity instanceof ThucPham thucPham) {
            response.setLoaiHang("THUC_PHAM");
            response.setNgaySanXuat(thucPham.getNgaySanXuat().toString());
            response.setNgayHetHan(thucPham.getNgayHetHan().toString());
            response.setNhaCungCap(thucPham.getNhaCungCap());
        } else if (entity instanceof SanhSu sanhSu) {
            response.setLoaiHang("SANH_SU");
            response.setNhaSanXuat(sanhSu.getNhaSanXuat());
            response.setNgayNhapKho(sanhSu.getNgayNhapKho().toString());
        } else if (entity instanceof DienMay dienMay) {
            response.setLoaiHang("DIEN_MAY");
            response.setThoiGianBaoHanh(dienMay.getThoiGianBaoHanh());
            response.setCongSuat(dienMay.getCongSuat());
        }

        return response;
    }
}
