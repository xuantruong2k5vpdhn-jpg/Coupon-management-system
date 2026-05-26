package com.example.MAUJAVA3.service;

import com.example.MAUJAVA3.entity.PhieuGiamGiaRequest;
import com.example.MAUJAVA3.entity.PhieuGiamGiaRespone;
import com.example.MAUJAVA3.repository.PhieuGiamGiaRepository;

import java.util.List;

public class PhieuGiamGiaService {
    PhieuGiamGiaRepository repo = new PhieuGiamGiaRepository();
    public List<PhieuGiamGiaRespone> getAll(){
        return repo.getAll();
    }
    public void update(PhieuGiamGiaRequest pgg){
        repo.update(pgg);
    }
    public PhieuGiamGiaRespone findByID(Integer id){
        return repo.findByID(id);
    }
    public List<PhieuGiamGiaRespone> timKiem(String loaiGiam){
        return repo.timKiem(loaiGiam);
    }
}
