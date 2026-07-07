package com.example.quanlyhanghoa.repository;

import com.example.quanlyhanghoa.entity.HangHoa;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HangHoaRepository extends JpaRepository<HangHoa, String> {

    boolean existsByMaHang(String maHang);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select h from HangHoa h where h.maHang = :maHang")
    Optional<HangHoa> findByMaHangForUpdate(@Param("maHang") String maHang);

}
