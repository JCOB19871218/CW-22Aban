package service.impl;

import model.Contact;
import repository.ConcatRepository;

import java.util.List;
import java.util.Optional;

public class ContactServiceImpl implements service.ContactService {
    private ConcatRepository contactRepository;

    public ContactServiceImpl(ConcatRepository concatRepository) {
        this.contactRepository= concatRepository;
    }

    @Override
    public void saveOrUpdate(Contact contact) {
        contactRepository.saveOrUpdate(contact);
    }

    @Override
    public Optional<Contact> findById(Long id) {
        return contactRepository.findById(id);
    }

    @Override
    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    @Override
    public void delete(Long id) {
    contactRepository.delete(id);
    }
}
