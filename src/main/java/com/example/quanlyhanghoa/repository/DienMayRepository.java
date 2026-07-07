package com.example.quanlyhanghoa.repository;

import com.example.quanlyhanghoa.entity.DienMay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DienMayRepository extends JpaRepository<DienMay, String> {

    List<DienMay> findBySoLuongTonLessThan(int soLuong);

}