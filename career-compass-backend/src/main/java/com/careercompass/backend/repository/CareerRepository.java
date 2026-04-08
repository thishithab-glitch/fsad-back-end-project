package com.careercompass.backend.repository;

import com.careercompass.backend.entity.Career;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareerRepository extends JpaRepository<Career, String> {
}
