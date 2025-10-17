package com.app.HealthNest_bknd_1_5_2.repository;

import com.app.HealthNest_bknd_1_5_2.model.Qualification;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class QualificationRepository extends SimpleJpaRepository<Qualification, String> {
    private final EntityManager em;
    public QualificationRepository(EntityManager em) {
        super(Qualification.class, em);
        this.em = em;
    }
    @Override
    public List<Qualification> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_bknd_1_5_2_377\".\"Qualification\"", Qualification.class).getResultList();
    }
}