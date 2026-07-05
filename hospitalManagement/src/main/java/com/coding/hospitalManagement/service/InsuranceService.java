package com.coding.hospitalManagement.service;

import com.coding.hospitalManagement.entity.Insurance;
import com.coding.hospitalManagement.entity.Patient;
import com.coding.hospitalManagement.repository.InsuranceRepository;
import com.coding.hospitalManagement.repository.PatientRespositoy;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRespositoy patientRespositoy;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRespositoy.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id"+patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);//bidirectional consistency maintainence

        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRespositoy.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found with id:"+patientId));
        patient.setInsurance(null);
        return patient;
    }
}
