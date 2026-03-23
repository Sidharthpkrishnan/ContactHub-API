package com.sidharth.contacthub.controller;

import com.sidharth.contacthub.model.Contact;
import com.sidharth.contacthub.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactRepository repository;

    // 1. READ ALL (GET)
    @GetMapping
    public List<Contact> getAll() {
        return repository.findAll();
    }

    // 2. CREATE (POST)
    @PostMapping
    public Contact create(@RequestBody Contact contact) {
        return repository.save(contact);
    }

    // 3. UPDATE (PUT)
    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @RequestBody Contact updatedDetails) {
        return repository.findById(id)
                .map(contact -> {
                    contact.setName(updatedDetails.getName());
                    contact.setEmail(updatedDetails.getEmail());
                    contact.setPhone(updatedDetails.getPhone());
                    return repository.save(contact);
                }).orElseThrow(() -> new RuntimeException("Contact not found with id " + id));
    }

    // 4. DELETE (DELETE)
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "Contact with ID " + id + " deleted successfully.";
    }

    // 5. READ ONE (GET by ID)
    @GetMapping("/{id}")
    public Contact getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found with id " + id));
    }
}