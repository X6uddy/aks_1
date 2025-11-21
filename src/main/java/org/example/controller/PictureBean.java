package org.example.controller;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import org.example.entity.Artist;
import org.example.entity.Picture;
import org.example.services.ArtistService;
import org.example.services.PictureService;

import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class PictureBean implements Serializable {

    @EJB
    private PictureService pictureService;

    @EJB
    private ArtistService artistService;

    private Picture picture = new Picture();

    public List<Picture> getAll() {
        return pictureService.findAll();
    }

    public List<Artist> getArtists() {
        return artistService.findAll();
    }

    public String edit(Long id) {
        picture = pictureService.find(id);
        return "/picture/form.xhtml?faces-redirect=true";
    }

    public String create() {
        picture = new Picture();
        return "/picture/form.xhtml?faces-redirect=true";
    }

    public String save() {
        pictureService.save(picture);
        return "/picture/list.xhtml?faces-redirect=true";
    }

    public String delete(Long id) {
        pictureService.delete(id);
        return "/picture/list.xhtml?faces-redirect=true";
    }

    public Picture getPicture() {
        return picture;
    }

    public void setPicture(Picture picture) {
        this.picture = picture;
    }
}

