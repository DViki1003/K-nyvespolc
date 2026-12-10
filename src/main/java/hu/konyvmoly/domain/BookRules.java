package hu.konyvmoly.domain;

public class BookRules {

    // 1. domainfüggvény: ISBN-10 vagy ISBN-13 formátum ellenőrzése
    public static boolean isValidIsbn(String isbn) {
        return isbn.matches("^(?:\\d{10}|\\d{13})$");
    }

    // 2. domainfüggvény: Törölhető-e a könyv?
    public static boolean canDeleteBook(Long ownerId, String status, Long requesterId) {
        if (ownerId == null || !ownerId.equals(requesterId)) {
            return false;
        }
        return "AVAILABLE".equals(status);
    }
}
