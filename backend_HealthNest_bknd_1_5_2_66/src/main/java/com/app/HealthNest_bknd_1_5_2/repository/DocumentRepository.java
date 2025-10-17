package com.app.HealthNest_bknd_1_5_2.repository;

import com.app.HealthNest_bknd_1_5_2.model.Document;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class DocumentRepository extends SimpleJpaRepository<Document, String> {
    private final EntityManager em;
    public DocumentRepository(EntityManager em) {
        super(Document.class, em);
        this.em = em;
    }
    @Override
    public List<Document> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_bknd_1_5_2_377\".\"Document\"", Document.class).getResultList();
    }
}