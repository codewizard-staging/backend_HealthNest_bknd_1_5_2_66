package com.app.HealthNest_bknd_1_5_2.repository;

import com.app.HealthNest_bknd_1_5_2.model.Clinic;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class ClinicRepository extends SimpleJpaRepository<Clinic, String> {
    private final EntityManager em;
    public ClinicRepository(EntityManager em) {
        super(Clinic.class, em);
        this.em = em;
    }
    @Override
    public List<Clinic> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_bknd_1_5_2_377\".\"Clinic\"", Clinic.class).getResultList();
    }
}