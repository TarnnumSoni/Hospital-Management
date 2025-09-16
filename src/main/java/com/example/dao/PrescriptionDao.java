package com.example.dao;

import com.example.model.Patient;
import com.example.model.Prescription;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class PrescriptionDao {
  public Prescription save(Prescription p) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = s.beginTransaction();
    s.saveOrUpdate(p);
    tx.commit();
    s.close();
    return p;
  }

  public List<Prescription> findByPatient(Patient patient) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Prescription> q = s.createQuery("from Prescription where patient = :p order by id desc", Prescription.class);
    q.setParameter("p", patient);
    List<Prescription> list = q.list();
    s.close();
    return list;
  }

  public Optional<Prescription> findById(Integer id) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Prescription p = s.get(Prescription.class, id);
    s.close();
    return Optional.ofNullable(p);
  }
}
