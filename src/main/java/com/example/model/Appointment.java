package com.example.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @ManyToOne
  private Patient patient;

  @ManyToOne
  private Doctor doctor;

  private LocalDateTime dateTime;

  private boolean approved;

  public Appointment() {
  }

  public Appointment(Patient patient, Doctor doctor, LocalDateTime dateTime) {
    this.patient = patient;
    this.doctor = doctor;
    this.dateTime = dateTime;
    this.approved = false;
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

  public LocalDateTime getDateTime() {
    return dateTime;
  }

  public void setDateTime(LocalDateTime dateTime) {
    this.dateTime = dateTime;
  }

  public boolean isApproved() {
    return approved;
  }

  public void setApproved(boolean approved) {
    this.approved = approved;
  }

  @Override
  public String toString() {
    return "Appointment{" + "id=" + id + ", patient=" + (patient != null ? patient.getName() : "null") +
        ", doctor=" + (doctor != null ? doctor.getName() : "null") + ", dateTime=" + dateTime +
        ", approved=" + approved + '}';
  }
}
