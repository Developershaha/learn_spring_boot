
package com.learnspringboot.repository.custom;

import com.learnspringboot.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepositoryCustomImpl
        implements StudentRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Student> findStudentCustom() {

        TypedQuery<Student> query =
                entityManager.createQuery(
                        "SELECT s FROM Student s",
                        Student.class
                );

        return query.getResultList();
    }
}
