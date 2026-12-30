package com.apprendreacoder.repository;

import com.apprendreacoder.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Utilisateur, Long> {

}
