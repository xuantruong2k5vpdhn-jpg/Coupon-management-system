package com.example.MAUJAVA3.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhieuGiamGiaRespone {
    private Integer id;
    private String ma;
    private String ten;
    private Integer soLuong;
    private String loaiGiam;
}
