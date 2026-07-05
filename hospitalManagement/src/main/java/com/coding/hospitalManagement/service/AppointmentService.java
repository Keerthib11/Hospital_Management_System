package com.coding.hospitalManagement.service;

import com.coding.hospitalManagement.entity.Appointment;
import com.coding.hospitalManagement.entity.Doctor;
import com.coding.hospitalManagement.entity.Patient;
import com.coding.hospitalManagement.repository.AppointmentRepository;
import com.coding.hospitalManagement.repository.DoctorRepository;
import com.coding.hospitalManagement.repository.PatientRespositoy;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRespositoy patientRespositoy;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId,Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRespositoy.findById(patientId).orElseThrow();

        if(appointment.getId()!= null) throw new IllegalArgumentException("Appointment should not have id");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);//tp maintain bidirectionly consistency

        return appointmentRepository.save(appointment);

    }
    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){


        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);// this will automatically call the update, because it dirty

        doctor.getAppointments().add(appointment);// just for bidirectionaly consistency
        return appointment;
    }
}
