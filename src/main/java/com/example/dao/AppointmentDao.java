package com.example.dao;

import com.example.model.Appointment;
import com.example.model.Doctor;
import com.example.model.Patient;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class AppointmentDao {
  public Appointment save(Appointment a) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = s.beginTransaction();
    s.saveOrUpdate(a);
    tx.commit();
    s.close();
    return a;
  }

  public Optional<Appointment> findById(Integer id) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Appointment a = s.get(Appointment.class, id);
    s.close();
    return Optional.ofNullable(a);
  }

  public List<Appointment> findByDoctor(Doctor doctor) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Appointment> q = s.createQuery("from Appointment where doctor = :d order by dateTime", Appointment.class);
    q.setParameter("d", doctor);
    List<Appointment> list = q.list();
    s.close();
    return list;
  }

  public List<Appointment> findByPatient(Patient patient) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Appointment> q = s.createQuery("from Appointment where patient = :p order by dateTime", Appointment.class);
    q.setParameter("p", patient);
    List<Appointment> list = q.list();
    s.close();
    return list;
  }

  public boolean isDoctorAvailable(Doctor doctor, LocalDateTime time) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Long> q = s.createQuery(
        "select count(a) from Appointment a where a.doctor = :d and a.dateTime = :dt", Long.class);
    q.setParameter("d", doctor);
    q.setParameter("dt", time);
    Long count = q.uniqueResult();
    s.close();
    return count == 0;
  }

  public List<Appointment> findPendingByDoctor(Doctor doctor) {
    Session s = HibernateUtil.getSessionFactory().openSession();
    Query<Appointment> q = s.createQuery("from Appointment where doctor = :d and approved = false order by dateTime",
        Appointment.class);
    q.setParameter("d", doctor);
    List<Appointment> list = q.list();
    s.close();
    return list;
  }
}
