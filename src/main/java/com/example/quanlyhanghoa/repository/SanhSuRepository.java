package com.example.quanlyhanghoa.repository;

import com.example.quanlyhanghoa.entity.SanhSu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SanhSuRepository extends JpaRepository<SanhSu, String> {

    List<SanhSu> findByNgayNhapKhoBefore(LocalDate ngay);

    List<SanhSu> findByNgayNhapKho(LocalDate ngayNhapKho);

    List<SanhSu> findByNgayNhapKhoBetween(LocalDate tuNgay, LocalDate denNgay);

}
