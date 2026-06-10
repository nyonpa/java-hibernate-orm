package com.ORM;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class StudentDAO {

    // CREATE
    public void save(Student student) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(student);

        tx.commit();
        session.close();
    }

    // READ (single)
    public Student get(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Student student = session.get(Student.class, id);

        session.close();
        return student;
    }

    // UPDATE
    public void update(int id, String name, String tech) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student student = session.get(Student.class, id);

        if (student != null) {
            student.setName(name);
            student.setTech(tech);
            session.merge(student);
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student student = session.get(Student.class, id);

        if (student != null) {
            session.remove(student);
        }

        tx.commit();
        session.close();
    }
}