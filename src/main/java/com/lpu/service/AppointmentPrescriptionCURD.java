package com.lpu.service;

import com.lpu.entity.*;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class AppointmentPrescriptionCURD{

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("hospital");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Appointment a1 = new Appointment();
        a1.setAppointDate(LocalDateTime.now());
        a1.setStatus("COMPLETED");
        a1.setReason("High Fever");
        Prescription p1 = new Prescription();
        p1.setMedicines("Paracetamol");
        p1.setDosage("Twice Daily");
        p1.setIssuedDate(LocalDate.now());
        p1.setActive(true);

        a1.setPrescription(p1);

        em.persist(a1);
        Appointment a2 = new Appointment();
        a2.setAppointDate(LocalDateTime.now().plusDays(1));
        a2.setStatus("SCHEDULED");
        a2.setReason("Routine Checkup");

        a2.setPrescription(null);

        em.persist(a2);

        em.getTransaction().commit();

        System.out.println("Appointments Saved\n");
        Appointment ap1 = em.find(Appointment.class, 1L);
        Appointment ap2 = em.find(Appointment.class, 2L);

        printAppointment(ap1);
        printAppointment(ap2);

        em.close();
        emf.close();
    }

    private static void printAppointment(Appointment appt) {
        System.out.println("Appointment ID: " + appt.getId());
        System.out.println("Reason: " + appt.getReason());
        System.out.println("Status: " + appt.getStatus());
        if (appt.getPrescription() != null) {
            System.out.println("Prescription Medicine: "
                    + appt.getPrescription().getMedicines());
            System.out.println("Dosage: "
                    + appt.getPrescription().getDosage());
        } else {
            System.out.println("No Prescription Issued");
        }
        System.out.println("------------------------------");
    }
}