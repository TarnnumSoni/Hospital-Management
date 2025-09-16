package com.example.dao;

import com.example.model.Doctor;
import com.example.model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class DoctorDao {
  public Doctor save(Doctor d) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = s.beginTransaction();
    s.saveOrUpdate(d);
    tx.commit();
    s.close();
    return d;
  }

  public Optional<Doctor> findByUser(User user) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Doctor> q = s.createQuery("from Doctor where user = :u", Doctor.class);
    q.setParameter("u", user);
    Doctor d = q.uniqueResult();
    s.close();
    return Optional.ofNullable(d);
  }

  public Optional<Doctor> findById(Integer id) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Doctor d = s.get(Doctor.class, id);
    s.close();
    return Optional.ofNullable(d);
  }

  public List<Doctor> findAll() {
    Session s = HibernateUtil.getSessionFactory().openSession();
    List<Doctor> list = s.createQuery("from Doctor", Doctor.class).list();
    s.close();
    return list;
  }

  public List<Doctor> findBySpeciality(String specialty) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Doctor> q = s.createQuery("from Doctor where lower(speciality) like :sp", Doctor.class);
    q.setParameter("sp", "%" + specialty.toLowerCase() + "%");
    List<Doctor> list = q.list();
    s.close();
    return list;
  }
}
