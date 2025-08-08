package com.wb21.daycare.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.Group;

public interface GroupRepository extends JpaRepository<Group, Long>{
    
}
