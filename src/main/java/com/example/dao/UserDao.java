package com.example.dao;

import com.example.model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Optional;

public class UserDao {
  public Optional<User> findByUsername(String username) {
    Session session = HibernateUtil.getSessionFactory().openSession();
    Query<User> q = session.createQuery("from User where username = :u", User.class);
    q.setParameter("u", username);
    User user = q.uniqueResult();
    session.close();
    return Optional.ofNullable(user);
  }

  public User save(User user) {
    Session session = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = session.beginTransaction();
    session.saveOrUpdate(user);
    tx.commit();
    session.close();
    return user;
  }

  public User authenticate(String username, String password) {
    Session session = HibernateUtil.getSessionFactory().openSession();
    Query<User> q = session.createQuery("from User where username = :u and password = :p", User.class);
    q.setParameter("u", username);
    q.setParameter("p", password);
    User user = q.uniqueResult();
    session.close();
    return user;
  }
}
