package org.example.controller;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import org.example.entity.Artist;
import org.example.services.ArtistService;

import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class ArtistBean implements Serializable {

    @EJB
    private ArtistService artistService;

    private Artist artist = new Artist();
    private Long id;

    public List<Artist> getAll() {
        return artistService.findAll();
    }

    public String edit(Long id) {
        this.id = id;
        artist = artistService.find(id);
        return "/artist/form.xhtml?faces-redirect=true";
    }

    public String create() {
        artist = new Artist();
        return "/artist/form.xhtml?faces-redirect=true";
    }

    public String save() {
        artistService.save(artist);
        return "/artist/list.xhtml?faces-redirect=true";
    }

    public String delete(Long id) {
        artistService.delete(id);
        return "/artist/list.xhtml?faces-redirect=true";
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

