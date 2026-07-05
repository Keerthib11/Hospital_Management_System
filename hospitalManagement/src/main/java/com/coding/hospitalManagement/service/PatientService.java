package com.coding.hospitalManagement.service;

import com.coding.hospitalManagement.entity.Patient;
import com.coding.hospitalManagement.repository.PatientRespositoy;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRespositoy patientRespositoy;
    @Transactional
    public Patient getPatientById(Long id) {
        Patient p1 = patientRespositoy.findById(id).orElseThrow();

        Patient p2 = patientRespositoy.findById(id).orElseThrow();

        System.out.println(p1==p2);
        p1.setName("Tillu");
        //patientRespositoy.save(p1);
        return p1;

    }
}
