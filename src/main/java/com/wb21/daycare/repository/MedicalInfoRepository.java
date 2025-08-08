package com.wb21.daycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.MedicalInfo;

public interface MedicalInfoRepository extends JpaRepository<MedicalInfo, Long>{
        MedicalInfo findByChild_Id(Long childId);

}
