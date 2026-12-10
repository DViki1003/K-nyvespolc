package hu.konyvmoly.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanRules {
    public static boolean canBorrowBook(Long ownerId, String status, Long borrowerId) {
        if (!"AVAILABLE".equals(status) || ownerId == null || borrowerId == null) {
            return false;
        }
        return !ownerId.equals(borrowerId);
    }

    public static long calculateOverdueDays(LocalDate dueDate, LocalDate currentDate) {
        long days = ChronoUnit.DAYS.between(dueDate, currentDate);
        return Math.max(days, 0);
    }
}
