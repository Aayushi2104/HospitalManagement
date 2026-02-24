package com.lpu.service;

import com.lpu.entity.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

public class DoctorAppointmentCRUD {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("hospital");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Doctor doctor = new Doctor();
        doctor.setName("Dr. Kapoor");
        doctor.setSpecialization("General Physician");
        doctor.setLicenseNo("LIC500");

        Appointment a1 = new Appointment();
        a1.setAppointDate(LocalDateTime.now());
        a1.setStatus("SCHEDULED");
        a1.setReason("Fever");

        Appointment a2 = new Appointment();
        a2.setAppointDate(LocalDateTime.now().plusDays(1));
        a2.setStatus("COMPLETED");
        a2.setReason("Checkup");

        Appointment a3 = new Appointment();
        a3.setAppointDate(LocalDateTime.now().plusDays(2));
        a3.setStatus("CANCELLED");
        a3.setReason("Emergency");

        doctor.getAppointments().add(a1);
        doctor.getAppointments().add(a2);
        doctor.getAppointments().add(a3);

        em.persist(doctor);

        em.getTransaction().commit();

        System.out.println("Doctor & Appointments Created\n");

        Appointment loadedAppt = em.find(Appointment.class, 1L);

        System.out.println("Appointment ID 1:");
        System.out.println("Reason: " + loadedAppt.getReason());
        System.out.println("Cannot access Doctor from Appointment (Unidirectional)\n");

        em.getTransaction().begin();

        Doctor loadedDoctor = em.find(Doctor.class, 1L);

        for (Appointment appt : loadedDoctor.getAppointments()) {
            if (appt.getStatus().equals("SCHEDULED")) {
                appt.setStatus("COMPLETED");
            }
        }

        em.getTransaction().commit();

        System.out.println("Scheduled Appointment Updated to Completed");

        em.close();
        emf.close();
    }
}