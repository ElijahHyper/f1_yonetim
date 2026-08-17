package com.example.f1_yonetim.repository;

import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.PartType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CarPartRepository extends JpaRepository<CarPart, Long> {
    Optional<CarPart> findByTeamIdAndPartType(Long teamId, PartType partType);
}