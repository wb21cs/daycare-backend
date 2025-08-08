package com.wb21.daycare.service;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wb21.daycare.model.Child;
import com.wb21.daycare.model.MedicalInfo;
import com.wb21.daycare.repository.ChildRepository;
import com.wb21.daycare.repository.MedicalInfoRepository;

@Service
public class MedicalInfoService {

    @Autowired
    private ChildRepository childRepository;

    @Autowired
    private MedicalInfoRepository medicalInfoRepository;


    public MedicalInfo getMedInfoByChildId(Long childId) {
        childRepository.findById(childId)
            .orElseThrow(() -> new NoSuchElementException("Child not found"));

        return medicalInfoRepository.findByChild_Id(childId);
    }

    public MedicalInfo createMedInfo(Long childId, MedicalInfo medicalInfo) {
        Child child = childRepository.findById(childId)
            .orElseThrow(() -> new NoSuchElementException("Child not found with ID: " + childId));

        medicalInfo.setChild(child);
        return medicalInfoRepository.save(medicalInfo);
    };
}
