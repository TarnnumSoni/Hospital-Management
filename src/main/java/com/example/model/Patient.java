package com.example.model;

import javax.persistence.*;

@Entity
@Table(name = "patients")
public class Patient {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String name;
  private Integer age;

  @OneToOne
  private User user;

  public Patient() {
  }

  public Patient(String name, Integer age, User user) {
    this.name = name;
    this.age = age;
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

  public Integer getAge() {
    return age;
  }

  public void setAge(Integer age) {
    this.age = age;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  @Override
  public String toString() {
    return "Patient{" + "id=" + id + ", name='" + name + '\'' + ", age=" + age + '}';
  }
}
