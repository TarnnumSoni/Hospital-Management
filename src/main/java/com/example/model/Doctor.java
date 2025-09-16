package com.example.model;

import javax.persistence.*;

@Entity
@Table(name = "doctors")
public class Doctor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String name;
  private String speciality;

  @OneToOne
  private User user;

  public Doctor() {
  }

  public Doctor(String name, String speciality, User user) {
    this.name = name;
    this.speciality = speciality;
    this.user = user;
  }

  // getters/setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getSpeciality() {
    return speciality;
  }

  public void setSpeciality(String speciality) {
    this.speciality = speciality;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  @Override
  public String toString() {
    return "Doctor{" + "id=" + id + ", name='" + name + '\'' + ", speciality='" + speciality + '\'' + '}';
  }
}
