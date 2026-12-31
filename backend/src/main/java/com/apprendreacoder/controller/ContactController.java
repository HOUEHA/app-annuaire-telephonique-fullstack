package com.apprendreacoder.controller;

import com.apprendreacoder.dto.ContactDTO;
import com.apprendreacoder.model.Contact;
import com.apprendreacoder.model.Utilisateur;
import com.apprendreacoder.service.ContactService;
import com.apprendreacoder.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;
    private final UtilisateurService utilisateurService;
    @Autowired
    public ContactController(ContactService contactService, UtilisateurService utilisateurService) {
        this.contactService = contactService;
        this.utilisateurService = utilisateurService;
    }
@GetMapping
public List<Contact> all(){
        return contactService.findAll();
}
@GetMapping("/{id}")
    public ResponseEntity<Contact> get(@PathVariable long id){
        return contactService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
}

@GetMapping("/search")
    public List<Contact> search(@RequestParam String q){
        return contactService.search(q);
}
@PostMapping
public ResponseEntity<Contact> create(@RequestBody ContactDTO dto){
        Utilisateur owner = utilisateurService.findById(dto.getUtilisateurId())
                .orElseThrow(()->new IllegalArgumentException("Le utilisateur n'existe pas"));
        //DTO Mapping
    Contact c = new Contact();

    c.setNom(dto.getNom());
    c.setPrenom(dto.getPrenom());
    c.setTelephone(dto.getTelephone());
    c.setEmail(dto.getEmail());
    c.setBureau(dto.getBureau());
    c.setDirection(dto.getDirection());
    c.setPoste(dto.getIntitulePoste());
    c.setUtilisateur(owner);

        Contact created =  contactService.create(c);
        return ResponseEntity.created(URI.create("/api/contacts/"+created.getId())).body(created);
}
}
