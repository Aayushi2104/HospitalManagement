package com.lpu.service;

import com.lpu.entity.*;
import jakarta.persistence.*;

public class DepartmentDoctorCRUD {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("hospital");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Department cardio = new Department();
        cardio.setName("Cardiology");
        cardio.setLocation("Block A");
        cardio.setHeadDoctorName("Dr. Sharma");

        Department neuro = new Department();
        neuro.setName("Neurology");
        neuro.setLocation("Block B");
        neuro.setHeadDoctorName("Dr. Mehta");

        Doctor d1 = new Doctor();
        d1.setName("Dr. Smith");
        d1.setSpecialization("Heart Specialist");
        d1.setLicenseNo("LIC101");

        Doctor d2 = new Doctor();
        d2.setName("Dr. Riya");
        d2.setSpecialization("Cardiac Surgeon");
        d2.setLicenseNo("LIC102");

        Doctor d3 = new Doctor();
        d3.setName("Dr. Amit");
        d3.setSpecialization("Brain Specialist");
        d3.setLicenseNo("LIC201");

        Doctor d4 = new Doctor();
        d4.setName("Dr. Neha");
        d4.setSpecialization("Neurosurgeon");
        d4.setLicenseNo("LIC202");

        cardio.addDoctor(d1);
        cardio.addDoctor(d2);

        neuro.addDoctor(d3);
        neuro.addDoctor(d4);

        em.persist(cardio);
        em.persist(neuro);

        em.getTransaction().commit();

        System.out.println("Departments and Doctors Created\n");




        Department loadedDept = em.find(Department.class, 1L);

        System.out.println("Doctors in Cardiology:");
        loadedDept.getDoctors().forEach(doc ->
                System.out.println(doc.getName()));


        Doctor loadedDoc = em.find(Doctor.class, 1L);

        System.out.println("\nDoctor's Department:");
        System.out.println(loadedDoc.getDepartment().getName());


        em.getTransaction().begin();

        Doctor drSmith = em.find(Doctor.class, 1L);
        Department newDept = em.find(Department.class, 2L);

        drSmith.getDepartment().removeDoctor(drSmith);
        newDept.addDoctor(drSmith);

        em.getTransaction().commit();

        System.out.println("\nDr. Smith Transferred\n");



        Department updatedCardio = em.find(Department.class, 1L);
        Department updatedNeuro = em.find(Department.class, 2L);

        System.out.println("Cardiology Doctors After Transfer:");
        updatedCardio.getDoctors().forEach(doc ->
                System.out.println(doc.getName()));

        System.out.println("\nNeurology Doctors After Transfer:");
        updatedNeuro.getDoctors().forEach(doc ->
                System.out.println(doc.getName()));

        em.close();
        emf.close();
    }
}