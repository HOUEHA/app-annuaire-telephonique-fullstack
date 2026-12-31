package com.apprendreacoder.service.impl;

import com.apprendreacoder.model.Contact;
import com.apprendreacoder.repository.ContactRepository;
import com.apprendreacoder.service.ContactService;

import java.util.List;
import java.util.Optional;

public class ContactServiceImpl implements ContactService {

    private final ContactRepository repo;

    public ContactServiceImpl(ContactRepository repo) {
        this.repo = repo;
    }

    public Optional<Contact> findById(Long id) {
        return repo.findById(id);
    }
    @Override
    public Contact create(Contact contact) {
        return repo.save(contact);
    }

    @Override
    public Contact update(Long id, Contact contact) {
        contact.setId(id) ;
        return repo.save(contact);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Contact> search(String nom) {
        return List.of();
    }

    public List<Contact> findAll(){
        return repo.findAll();
    }
}