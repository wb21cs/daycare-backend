package com.wb21.daycare.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.ParentChild;
import com.wb21.daycare.model.keys.ParentChildId;

public interface ParentChildRepository extends JpaRepository<ParentChild, ParentChildId> {
    List<ParentChild> findByChild_Id(Long childId);

    List<ParentChild> findByParent_Id(Long parentId);
}
