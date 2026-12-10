package hu.konyvmoly.repository;

import hu.konyvmoly.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
