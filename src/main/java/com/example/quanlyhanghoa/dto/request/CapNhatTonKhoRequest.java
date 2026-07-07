package com.example.quanlyhanghoa.dto.request;

import jakarta.validation.constraints.NotNull;

public class CapNhatTonKhoRequest {

    @NotNull(message = "So luong thay doi khong duoc de trong")
    private Integer soLuongThayDoi;

    private String lyDo;

    public Integer getSoLuongThayDoi() {
        return soLuongThayDoi;
    }

    public void setSoLuongThayDoi(Integer soLuongThayDoi) {
        this.soLuongThayDoi = soLuongThayDoi;
    }

    public String getLyDo() {
        return lyDo;
    }

    public void setLyDo(String lyDo) {
        this.lyDo = lyDo;
    }
}
