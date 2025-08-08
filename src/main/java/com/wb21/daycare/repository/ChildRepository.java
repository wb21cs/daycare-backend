package com.wb21.daycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.Child;

public interface ChildRepository extends JpaRepository<Child, Long> {
}
