package com.coding.hospitalManagement;

import com.coding.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.coding.hospitalManagement.entity.Patient;
import com.coding.hospitalManagement.repository.PatientRespositoy;
import com.coding.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest

public class PatientTests {
    @Autowired
    private PatientRespositoy patientRespositoy;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){

//        List<Patient> patientList = patientRespositoy.findAll();
//        System.out.println(patientList);
//        Above code will get the same output but with N+1
        List<Patient> patientList = patientRespositoy.findAllPatientWithAppointment();
        System.out.println(patientList);


//        Patient p1 = new Patient();
//        patientRespositoy.save(p1);

    }

    @Test
    public void testTransactionMethods() {

//        Patient patient = patientService.getPatientById(1L);
//        System.out.println(patient);
//        Patient patient = patientRespositoy.findByName("Diya Patel");
//        List<Patient> patientList = patientRespositoy.findByBirthDateOrEmail(LocalDate.of(1988, 3, 15), "diya.patel@example.com");
//        List<Patient> patientList = patientRespositoy.findByNameContainingOrderByIdDesc("Di");
//
//        List<Patient> patientList = patientRespositoy.findByBornAfterDate(LocalDate.of(1993,3,14));

        Page<Patient> patientList = patientRespositoy.findAllPatients(PageRequest.of(0,2, Sort.by("name")));

        for (Patient patient : patientList) {
            System.out.println(patient);
        }
//
//        List<Object[]> bloodGroupList = patientRespositoy.countEachBloodGroupType();
//        for(Object[] objects: bloodGroupList){
//            System.out.println(objects[0] +" "+objects[1]);
//        }

//        int rowsUpdated = patientRespositoy.updateNameWithId("Arav Sharma",1L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRespositoy.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponseEntity: bloodGroupList){
//            System.out.println(bloodGroupCountResponseEntity);
//        }
    }

}
