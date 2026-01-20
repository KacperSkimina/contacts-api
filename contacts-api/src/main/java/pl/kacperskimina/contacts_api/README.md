# Contacts API - System Zarządzania Kontaktami

Projekt realizujący bezpieczne REST API do zarządzania bazą kontaktów.

## 🚀 Funkcjonalności (Realizacja wymagań na 4.0 - 5.0)

1. **Pełny CRUD**: Kompletna obsługa metod HTTP (GET, POST, PUT, DELETE).
2. **Bezpieczeństwo i Autoryzacja**:
    * Dostęp do API zabezpieczony logowaniem (Spring Security).
    * Dane logowania: `admin` / `password`.
    * Wymóg: "Użytkownik może zarządzać kontaktami po odpowiednim przedstawieniu się".
3. **Szyfrowanie Danych**:
    * Numery telefonów są maskowane (kodowanie Base64) przed zapisem w bazie danych.
4. **Integracja z Zewnętrznym API**:
    * Automatyczne generowanie awatarów dla kontaktów przy użyciu serwisu **DiceBear API**.
    * Endpoint: `/api/contacts/{id}/avatar`.
5. **Baza Danych**:
    * Zastosowanie bazy SQLite (plik `contacts.db`).
6. **Dokumentacja**:
    * Automatyczna dokumentacja OpenAPI / Swagger UI.

## 🛠️ Uruchomienie

1. Otwórz projekt w IntelliJ IDEA.
2. Uruchom klasę `ContactsApiApplication`.
3. Dokumentacja API dostępna pod adresem: `http://localhost:8080/swagger-ui.html`
4. Dane logowania do Swaggera/Przeglądarki:
    * **Login:** admin
    * **Hasło:** password

## 📚 Technologie
* Java 17
* Spring Boot 3 (Web, Data JPA, Security)
* SQLite & Hibernate
* OpenAPI (Swagger)