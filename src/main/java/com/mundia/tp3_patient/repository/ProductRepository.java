package com.mundia.tp3_patient.repository;

import com.mundia.tp3_patient.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
