package repository.impl;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import model.Contact;
import repository.ConcatRepository;

import java.util.List;
import java.util.Optional;

public class ContactRepositoryImpl implements ConcatRepository {
    private EntityManagerFactory emf;

    public ContactRepositoryImpl(EntityManagerFactory emf) {
        this.emf = emf;
    }


    @Override
    public void saveOrUpdate(Contact contact) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (contact.getId() == null) {
                em.persist(contact);
            } else {
                em.merge(contact);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new EntityExistsException("Contact exist");
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Contact> findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return Optional.ofNullable(em.find(Contact.class, id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Contact> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Contact> contacts = em.createQuery("select c from Contact c", Contact.class).getResultList();
        em.close();
        return contacts;
    }


    @Override
    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        Optional<Contact> findContact = Optional.empty();
        if (id > 0) {
            findContact = findById(id);
        }
        if (findContact.get().getId() != null) {
            try {
                em.getTransaction().begin();
                em.remove(findContact.get());
                em.getTransaction().commit();
            } catch (Exception e) {
                throw new EntityExistsException("Contact exist");
            } finally {
                em.close();
            }
        }
    }
}
