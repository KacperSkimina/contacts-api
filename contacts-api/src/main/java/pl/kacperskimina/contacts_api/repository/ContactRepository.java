package pl.kacperskimina.contacts_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kacperskimina.contacts_api.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
