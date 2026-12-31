package com.apprendreacoder.service;

import com.apprendreacoder.model.Contact;
import com.apprendreacoder.model.Utilisateur;

import java.util.List;
import java.util.Optional;

public interface UtilisateurService {
     List<Utilisateur> findAll();
     Optional<Utilisateur> findById(long id);
     Utilisateur create(Utilisateur u);

    boolean existsByEmail(String email);
    //Utilisateur update(Utilisateur u);

}
