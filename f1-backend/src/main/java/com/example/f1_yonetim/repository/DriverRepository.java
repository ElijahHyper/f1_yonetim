package com.example.f1_yonetim.repository;

import com.example.f1_yonetim.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface DriverRepository extends JpaRepository<Driver, String> {
}
