package br.edu.faculdade.biblioteca.infrastructure.persistence;

import br.edu.faculdade.biblioteca.domain.model.Book;
import br.edu.faculdade.biblioteca.domain.model.BookStatus;
import br.edu.faculdade.biblioteca.domain.model.Reservation;
import br.edu.faculdade.biblioteca.domain.model.Role;
import br.edu.faculdade.biblioteca.domain.model.UserAccount;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryLibraryDatabase {
    private final Map<UUID, UserAccount> users = new ConcurrentHashMap<>();
    private final Map<UUID, Book> books = new ConcurrentHashMap<>();
    private final Map<UUID, Reservation> reservations = new ConcurrentHashMap<>();

    public InMemoryLibraryDatabase() {
        seedUsers();
        seedBooks();
    }

    public Optional<UserAccount> findUserByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Optional<UserAccount> findUserById(UUID id) {
        return Optional.ofNullable(users.get(id));
    }

    public List<UserAccount> findAllUsers() {
        return new ArrayList<>(users.values());
    }

    public List<Book> findAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> findBookById(UUID id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book saveBook(Book book) {
        books.put(book.getId(), book);
        return book;
    }

    public List<Reservation> findAllReservations() {
        return new ArrayList<>(reservations.values());
    }

    public Reservation saveReservation(Reservation reservation) {
        reservations.put(reservation.getId(), reservation);
        return reservation;
    }

    public Optional<Reservation> findReservationById(UUID id) {
        return Optional.ofNullable(reservations.get(id));
    }

    private void seedUsers() {
        addUser("Administrador Biblioteca", "admin@faculdade.edu", "admin123", Role.ADMIN, "Biblioteca");
        addUser("Ana Souza", "ana@faculdade.edu", "aluno123", Role.STUDENT, "Sistemas de Informacao");
        addUser("Joao Pereira", "joao@faculdade.edu", "aluno123", Role.STUDENT, "Engenharia de Software");
    }

    private void seedBooks() {
        addBook("Clean Code", "Robert C. Martin", "9780132350884", "Programacao", 5, 5, "A1-01",
                "Boas praticas para escrever codigo limpo e sustentavel.");
        addBook("Domain-Driven Design", "Eric Evans", "9780321125217", "Arquitetura", 3, 3, "A1-02",
                "Modelagem de software com foco no dominio do negocio.");
        addBook("Introducao a Banco de Dados", "C. J. Date", "9788535212730", "Banco de Dados", 4, 2, "B2-07",
                "Fundamentos de modelagem, SQL e administracao de dados.");
        addBook("Sistemas Operacionais Modernos", "Andrew S. Tanenbaum", "9788543005676", "Computacao", 2, 1, "C3-04",
                "Conceitos essenciais de processos, memoria e sistemas de arquivos.");
        addBook("Engenharia de Software", "Ian Sommerville", "9788543024974", "Engenharia", 6, 6, "D1-08",
                "Processos, requisitos, arquitetura e qualidade de software.");
    }

    private void addUser(String name, String email, String password, Role role, String course) {
        UUID id = UUID.randomUUID();
        users.put(id, new UserAccount(id, name, email, password, role, course, true));
    }

    private void addBook(
            String title,
            String author,
            String isbn,
            String category,
            int totalCopies,
            int availableCopies,
            String shelfLocation,
            String description
    ) {
        UUID id = UUID.randomUUID();
        books.put(id, new Book(id, title, author, isbn, category, totalCopies, availableCopies, shelfLocation,
                description, BookStatus.ACTIVE));
    }
}
