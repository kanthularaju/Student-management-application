package com.example.studentmanagement;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class StudentDAO {

    private SessionFactory sessionFactory = Utility.getSessionFactory();

    public void insert(Student s) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();
        session.persist(s);
        session.getTransaction().commit();

        session.close();
    }

    public Student find(int id) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();

        Student s = session.find(Student.class, id);

        session.getTransaction().commit();
        session.close();

        return s;
    }

    public void update(int id, String name, String email, String course, int age) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();

        Student s = session.find(Student.class, id);

        if (s != null) {
            s.setName(name);
            s.setEmail(email);
            s.setCourse(course);
            s.setAge(age);

            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }

        session.getTransaction().commit();
        session.close();
    }

    public void delete(int id) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();

        Student s = session.find(Student.class, id);

        if (s != null) {
            session.remove(s);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }

        session.getTransaction().commit();
        session.close();
    }

    public void displayAll() {
        Session session = sessionFactory.openSession();

        List<Student> students =
                session.createQuery("from Student", Student.class).list();

        for (Student s : students) {
            System.out.println(
                    s.getId() + " " +
                    s.getName() + " " +
                    s.getEmail() + " " +
                    s.getCourse() + " " +
                    s.getAge()
            );
        }

        session.close();
    }
}