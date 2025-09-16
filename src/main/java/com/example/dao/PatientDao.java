package com.example.dao;

import com.example.model.Patient;
import com.example.model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class PatientDao {
  public Patient save(Patient p) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = s.beginTransaction();
    s.saveOrUpdate(p);
    tx.commit();
    s.close();
    return p;
  }

  public Optional<Patient> findByUser(User user) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Patient> q = s.createQuery("from Patient where user = :u", Patient.class);
    q.setParameter("u", user);
    Patient p = q.uniqueResult();
    s.close();
    return Optional.ofNullable(p);
  }

  public Optional<Patient> findById(Integer id) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Patient p = s.get(Patient.class, id);
    s.close();
    return Optional.ofNullable(p);
  }

  public List<Patient> findAll() {
    Session s = HibernateUtil.getSessionFactory().openSession();
    List<Patient> list = s.createQuery("from Patient", Patient.class).list();
    s.close();
    return list;
  }
}
