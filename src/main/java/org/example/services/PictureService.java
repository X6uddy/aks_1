package org.example.services;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.entity.Picture;

import java.util.List;

@Stateless
public class PictureService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    public List<Picture> findAll() {
        String jpqlQuery = "SELECT p FROM Picture p JOIN FETCH p.artist ORDER BY p.title";
        return em.createQuery(jpqlQuery, Picture.class).getResultList();
    }

    public Picture find(Long id) {
        return em.find(Picture.class, id);
    }

    public Picture save(Picture picture) {
        if (picture.getId() == null) {
            em.persist(picture);
            return picture;
        } else {
            return em.merge(picture);
        }
    }

    public void delete(Long id) {
        Picture picture = em.find(Picture.class, id);
        if (picture != null) {
            em.remove(picture);
        }
    }
}

