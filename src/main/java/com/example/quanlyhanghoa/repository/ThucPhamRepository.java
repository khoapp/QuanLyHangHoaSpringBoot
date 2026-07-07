package com.example.quanlyhanghoa.repository;

import com.example.quanlyhanghoa.entity.ThucPham;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ThucPhamRepository extends JpaRepository<ThucPham, String> {

    boolean existsByMaHang(String maHang);

    Optional<ThucPham> findByMaHang(String maHang);

    List<ThucPham> findByNgayHetHanBefore(LocalDate ngay);

}