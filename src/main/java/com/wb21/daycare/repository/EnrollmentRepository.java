package com.wb21.daycare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.Enrollment;
import com.wb21.daycare.model.Enrollment.Status;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByChild_Id(Long childId);
    List<Enrollment> findByStatus(Status status);
}
