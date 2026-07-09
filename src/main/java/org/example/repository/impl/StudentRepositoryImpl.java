package org.example.repository.impl;

import org.example.config.DatabaseConfig;
import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {
    private static final SessionFactory sessionFactory= DatabaseConfig.getSessionFactory();
    @Override
    public void saveOwner(Student student) {
        try (Session session= sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(student);
            session.getTransaction().commit();
        }

    }

    @Override
    public Student findOwner(int studentId) {
        try(Session session=sessionFactory.openSession()){
            return session.find(Student.class,studentId);
        }

    }

    @Override
    public void updatePetDetails(int studentId, String courseName) {
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.setCourse_name(courseName);
            session.merge(student);
            session.getTransaction().commit();

        }

    }

    @Override
    public void deleteOwner(int studentId) {
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            session.remove(session.find(Student.class,studentId));
            session.getTransaction().commit();
        }

    }


}
