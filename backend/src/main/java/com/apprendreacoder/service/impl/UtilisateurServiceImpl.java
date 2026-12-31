package com.apprendreacoder.service.impl;

import com.apprendreacoder.model.Utilisateur;
import com.apprendreacoder.repository.UtilisateurRepository;
import com.apprendreacoder.service.UtilisateurService;

import java.util.List;
import java.util.Optional;

public class UtilisateurServiceImpl implements UtilisateurService {

    public final UtilisateurRepository repo;
    public UtilisateurServiceImpl(UtilisateurRepository repo) {
        this.repo = repo;
    }
    @Override
    public List<Utilisateur> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Utilisateur> findById(long id) {
        return repo.findById(id);
    }

    @Override
    public Utilisateur create(Utilisateur u) {
        if(repo.existsByEmail(u.getEmail())){
            throw new IllegalArgumentException("Email déjà utilisé");
        }
        return repo.save(u);
    }

    @Override
    public boolean existsByEmail(String email) {
        return false;
    }
}
