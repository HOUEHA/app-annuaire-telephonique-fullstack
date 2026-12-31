package com.apprendreacoder.service;

import com.apprendreacoder.model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {
    Contact create(Contact contact);
    Contact update(Long id, Contact contact);
    void delete(Long id);
    List<Contact> search(String nom);
    List<Contact> findAll();
    Optional<Contact> findById(Long id);

}
