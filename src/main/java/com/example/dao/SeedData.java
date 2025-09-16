package com.example.dao;

import com.example.model.*;

public class SeedData {
  public static void seed() {
    UserDao userDao = new UserDao();
    PatientDao patientDao = new PatientDao();
    DoctorDao doctorDao = new DoctorDao();

    if (userDao.findByUsername("admin").isEmpty()) {
      User admin = new User("admin", "adminpass", User.Role.ADMIN);
      userDao.save(admin);
      System.out.println("Created admin/adminpass");
    }
    if (userDao.findByUsername("patient1").isEmpty()) {
      User u = new User("patient1", "patientpass", User.Role.PATIENT);
      userDao.save(u);
      Patient p = new Patient("John Patient", 30, u);
      patientDao.save(p);
      System.out.println("Created patient1/patientpass");
    }
    if (userDao.findByUsername("doc1").isEmpty()) {
      User u = new User("doc1", "docpass", User.Role.DOCTOR);
      userDao.save(u);
      Doctor d = new Doctor("Dr. Smith", "Cardiology", u);
      doctorDao.save(d);
      System.out.println("Created doc1/docpass");
    }
  }
}
