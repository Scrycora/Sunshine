package com.pbo2.Sunshine.service;

import org.springframework.stereotype.Service;

import com.pbo2.Sunshine.model.Barang;
import com.pbo2.Sunshine.repository.BarangRepository;

@Service
public class BarangService {
    private final BarangRepository barangRepository;

    public java.util.List<Barang> getAllBarang() {
        return barangRepository.findAll();
    }

    public BarangService(BarangRepository barangRepository) {
        this.barangRepository = barangRepository;
    }

    public Barang getBarangByKode(String kodeBarang) {
        return barangRepository.findById(kodeBarang).orElse(null);
    }

    public void tambahBarang(Barang barang) {
        barangRepository.save(barang);
    }

    public void updateBarang(Barang barang) {
        barangRepository.save(barang);
    }

    public void hapusBarang(String kodeBarang) {
        barangRepository.deleteById(kodeBarang);
    }
}
