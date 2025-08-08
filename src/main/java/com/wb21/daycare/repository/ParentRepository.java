package com.wb21.daycare.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.Parent;


public interface ParentRepository extends JpaRepository<Parent, Long> {

    Optional<Parent> findByUserId(Long userId);
}
