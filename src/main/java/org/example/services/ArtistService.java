package org.example.services;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.entity.Artist;

import java.util.List;

@Stateless
public class ArtistService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    public List<Artist> findAll() {
        String queryString = "SELECT a FROM Artist a ORDER BY a.fullName";
        return em.createQuery(queryString, Artist.class).getResultList();
    }

    public Artist find(Long id) {
        return em.find(Artist.class, id);
    }

    public Artist save(Artist artist) {
        if (artist.getId() == null) {
            em.persist(artist);
            return artist;
        } else {
            return em.merge(artist);
        }
    }

    public void delete(Long id) {
        Artist artist = em.find(Artist.class, id);
        if (artist != null) {
            em.remove(artist);
        }
    }
}

