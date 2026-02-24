package com.lpu.service;

import com.lpu.entity.*;
import jakarta.persistence.*;

import java.time.LocalDate;

public class PatientCRUD {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("hospital");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        for(int i = 1; i <= 3; i++) {
            MedicalRecord record = new MedicalRecord();
            record.setRecordDate(LocalDate.now());
            record.setDiagnosis("Flu " + i);
            record.setNotes("Rest 3 days - Case " + i);
            Patient patient = new Patient();
            patient.setName("Patient " + i);
            patient.setDob(LocalDate.of(2000+i, 5, 10));
            patient.setBloodGroup("O+");
            patient.setPhone("99999" + i);
            patient.setMedicalRecord(record);
            em.persist(patient);
        }

        em.getTransaction().commit();
        System.out.println("Multiple Patients Created Successfully\n");

        Patient p1 = em.find(Patient.class, 1L);

        if(p1 != null) {
            System.out.println("Reading Patient ID 1:");
            System.out.println("Name: " + p1.getName());
            System.out.println("Diagnosis: "
                    + p1.getMedicalRecord().getDiagnosis());
            System.out.println();
        }


        MedicalRecord r1 = em.find(MedicalRecord.class, 1L);

        System.out.println("Loading MedicalRecord Directly:");
        System.out.println("Diagnosis: " + r1.getDiagnosis());
        System.out.println("Cannot access Patient from MedicalRecord (Unidirectional)");
        System.out.println();


        em.getTransaction().begin();

        Patient updatePatient = em.find(Patient.class, 2L);

        updatePatient.getMedicalRecord()
                .setNotes("Updated: Follow-up required");

        em.getTransaction().commit();

        System.out.println("Patient ID 2 Updated Successfully\n");


        em.getTransaction().begin();

        Patient deletePatient = em.find(Patient.class, 3L);

        em.remove(deletePatient);

        em.getTransaction().commit();

        System.out.println("Patient ID 3 Deleted Successfully");
        System.out.println("Associated MedicalRecord also deleted (Cascade)\n");

        em.close();
        emf.close();
    }
}