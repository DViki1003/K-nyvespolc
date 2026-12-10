package hu.konyvmoly.controller;

import hu.konyvmoly.domain.BookRules;
import hu.konyvmoly.model.Book;
import hu.konyvmoly.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book) {
        if (!BookRules.isValidIsbn(book.getIsbn())) {
            return ResponseEntity.badRequest().body("Érvénytelen ISBN-10 vagy ISBN-13 formátum.");
        }
        book.setStatus("AVAILABLE");
        Book saved = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id, @RequestParam Long requesterId) {
        return bookRepository.findById(id)
                .map(book -> {
                    if (!BookRules.canDeleteBook(book.getOwnerId(), book.getStatus(), requesterId)) {
                        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                                .body("A könyv nem törölhető (csak a tulajdonos törölheti, ha AVAILABLE státuszú).");
                    }
                    bookRepository.delete(book);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
