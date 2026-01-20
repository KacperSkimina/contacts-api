package pl.kacperskimina.contacts_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;
import pl.kacperskimina.contacts_api.entity.Contact;
import pl.kacperskimina.contacts_api.repository.ContactRepository;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin("*")
public class ContactController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ContactController.class);

    private final ContactRepository repository;

    public ContactController(ContactRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Contact> getAll() {
        log.info("ZAPYTANIE: Pobrano listę wszystkich kontaktów z bazy danych.");
        return repository.findAll();
    }

    // POST add contact
    @PostMapping
    public Contact add(@RequestBody Contact contact) {
        // Bardzo proste szyfrowanie Base64 dla pola telefonu
        String encoded = java.util.Base64.getEncoder().encodeToString(contact.getPhone().getBytes());
        contact.setPhone(encoded);
        return repository.save(contact);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @RequestBody Contact updated) {
        return repository.findById(id).map(c -> {
            c.setName(updated.getName());
            c.setEmail(updated.getEmail());
            c.setPhone(updated.getPhone());
            return repository.save(c);
        }).orElseGet(() -> {
            updated.setId(id);
            return repository.save(updated);
        });
    }

    @Operation(summary = "Pobiera link do awatara kontaktu", description = "Generuje unikalny obrazek na podstawie imienia kontaktu przy użyciu zewnętrznego API DiceBear")
    @GetMapping("/{id}/avatar")
    public String getAvatar(@PathVariable Long id) {
        // 1. Znajdujemy kontakt w naszej bazie SQLite
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND, "Nie znaleziono kontaktu o tym ID"));

        // 2. Przygotowujemy imię do URL (usuwamy spacje)
        String seed = contact.getName().replaceAll("\\s+", "");

        // 3. Zwracamy link do zewnętrznego API
        // To jest prawdziwa integracja: Twoje API "wie", gdzie znaleźć zasób dla danego kontaktu
        return "https://api.dicebear.com/7.x/avataaars/svg?seed=" + seed;
    }
}