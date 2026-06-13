package com.pbo2.Sunshine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pbo2.Sunshine.model.Barang;

public interface BarangRepository extends JpaRepository<Barang, String> {
}