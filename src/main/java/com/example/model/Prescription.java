package com.example.model;

import javax.persistence.*;

@Entity
@Table(name = "prescriptions")
public class Prescription {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @ManyToOne
  private Patient patient;

  @ManyToOne
  private Doctor doctor;

  private String medicine;
  private String dosage; // e.g. "2 times per day"
  private String nextVisit; // e.g. "2025-09-20"

  public Prescription() {
  }

  public Prescription(Patient patient, Doctor doctor, String medicine, String dosage, String nextVisit) {
    this.patient = patient;
    this.doctor = doctor;
    this.medicine = medicine;
    this.dosage = dosage;
    this.nextVisit = nextVisit;
  }

  // getters/setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Patient getPatient() {
    return patient;
  }

  public void setPatient(Patient patient) {
    this.patient = patient;
  }

  public Doctor getDoctor() {
    return doctor;
  }

  public void setDoctor(Doctor doctor) {
    this.doctor = doctor;
  }

  public String getMedicine() {
    return medicine;
  }

  public void setMedicine(String medicine) {
    this.medicine = medicine;
  }

  public String getDosage() {
    return dosage;
  }

  public void setDosage(String dosage) {
    this.dosage = dosage;
  }

  public String getNextVisit() {
    return nextVisit;
  }

  public void setNextVisit(String nextVisit) {
    this.nextVisit = nextVisit;
  }

  @Override
  public String toString() {
    return "Prescription{" + "id=" + id + ", patient=" + (patient != null ? patient.getName() : "null") +
        ", doctor=" + (doctor != null ? doctor.getName() : "null") + ", medicine='" + medicine + '\'' +
        ", dosage='" + dosage + '\'' + ", nextVisit='" + nextVisit + '\'' + '}';
  }
}
