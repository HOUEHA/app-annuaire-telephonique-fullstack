package com.apprendreacoder.controller;

import com.apprendreacoder.model.Utilisateur;
import com.apprendreacoder.repository.UtilisateurRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final UtilisateurRepository utilisateurRepository;

    public TestController(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @GetMapping("/api/test")
    public String testDatabase() {
        Utilisateur u = new Utilisateur("Constant", "constant.houeha@gmail.com","123");
        utilisateurRepository.save(u);
        return "Utilisateur récupéré avec l'id" + u.getId();
    }

}
