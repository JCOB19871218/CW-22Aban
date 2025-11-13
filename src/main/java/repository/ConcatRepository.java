package repository;

import model.Contact;

import java.util.List;
import java.util.Optional;

public interface ConcatRepository {

    void saveOrUpdate(Contact contact);
    Optional<Contact> findById(Long id);
    List<Contact> findAll();
    void delete(Long id);
}
