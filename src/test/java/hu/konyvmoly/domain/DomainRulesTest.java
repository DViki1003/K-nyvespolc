package hu.konyvmoly.domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class DomainRulesTest {

    // --- 1. csapattag (Amina) tesztjei ---
    @Test
    void isValidIsbn_acceptsValidAndRejectsInvalid() {
        assertTrue(BookRules.isValidIsbn("9780132350884"));
        assertTrue(BookRules.isValidIsbn("0-13-235088-2"));
        assertFalse(BookRules.isValidIsbn("12345"));
        assertFalse(BookRules.isValidIsbn(null));
    }

    @Test
    void canDeleteBook_allowsOnlyOwnerWhenAvailable() {
        assertTrue(BookRules.canDeleteBook(10L, "AVAILABLE", 10L));
        assertFalse(BookRules.canDeleteBook(10L, "AVAILABLE", 99L));
        assertFalse(BookRules.canDeleteBook(10L, "BORROWED", 10L));
    }

    // --- 2. csapattag (Viktória) tesztjei ---
    @Test
    void canBorrowBook_preventsBorrowingOwnOrUnavailableBook() {
        assertTrue(LoanRules.canBorrowBook(10L, "AVAILABLE", 20L));
        assertFalse(LoanRules.canBorrowBook(10L, "AVAILABLE", 10L));
        assertFalse(LoanRules.canBorrowBook(10L, "REQUESTED", 20L));
    }

    @Test
    void calculateOverdueDays_returnsCorrectOverdueCount() {
        LocalDate due = LocalDate.of(2026, 12, 1);
        assertEquals(4, LoanRules.calculateOverdueDays(due, LocalDate.of(2026, 12, 5)));
        assertEquals(0, LoanRules.calculateOverdueDays(due, LocalDate.of(2026, 11, 28)));
    }
}
