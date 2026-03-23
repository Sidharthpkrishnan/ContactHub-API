package com.sidharth.contacthub.repository;

import com.sidharth.contacthub.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    // No code needed!
    // JpaRepository gives you: save(), findAll(), findById(), and deleteById() automatically.
}