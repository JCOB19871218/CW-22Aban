package service;

import model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {
    void saveOrUpdate(Contact contact);
    Optional<Contact> findById(Long id);
    List<Contact> findAll();
    void delete(Long id);
}
