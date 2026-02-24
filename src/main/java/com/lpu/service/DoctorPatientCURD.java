package com.lpu.service;

import com.lpu.entity.*;
import jakarta.persistence.*;

public class DoctorPatientCURD {

    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("hospital");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Doctor mehta = new Doctor();
        mehta.setName("Dr. Mehta");
        Doctor singh = new Doctor();
        singh.setName("Dr. Singh");
        Patient ali = new Patient();
        ali.setName("Ali");
        Patient priya = new Patient();
        priya.setName("Priya");
        Patient raj = new Patient();
        raj.setName("Raj");
        mehta.addPatient(ali);
        mehta.addPatient(priya);
        singh.addPatient(ali);
        singh.addPatient(raj);
        em.persist(mehta);
        em.persist(singh);
        em.getTransaction().commit();
        System.out.println("Assignments Saved");
        em.close();
        emf.close();
    }
}