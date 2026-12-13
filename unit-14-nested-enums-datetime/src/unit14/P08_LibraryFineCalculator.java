package unit14;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * P08 - Real world: a library fine calculator combining enums, java.time and BigDecimal.
 *   - due date = issue date + loan days (by member type), moved past Sundays and holidays
 *   - fine per late day depends on the item type (enum with fields)
 *   - fines are capped and calculated exactly with BigDecimal
 *
 * @author sandeeprsuthar
 */
public class P08_LibraryFineCalculator {

    enum MemberType { STUDENT(14), FACULTY(60), ALUMNI(7);
        final int loanDays; MemberType(int d) { loanDays = d; } }

    enum ItemType { BOOK("2.00", "200"), REFERENCE("10.00", "1000"), DVD("5.50", "300");
        final BigDecimal perDay, cap;
        ItemType(String perDay, String cap) { this.perDay = new BigDecimal(perDay); this.cap = new BigDecimal(cap); }
    }

    static final Set<LocalDate> HOLIDAYS = new HashSet<>(Arrays.asList(LocalDate.of(2026, 12, 25), LocalDate.of(2027, 1, 1), LocalDate.of(2027, 1, 26)));
    static final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd MMM yyyy (EEE)");

    static LocalDate dueDate(LocalDate issued, MemberType m) {
        LocalDate due = issued.plusDays(m.loanDays);
        while (due.getDayOfWeek() == DayOfWeek.SUNDAY || HOLIDAYS.contains(due)) due = due.plusDays(1);   // library closed
        return due;
    }

    static void returnItem(String title, ItemType item, MemberType member, LocalDate issued, LocalDate returned) {
        LocalDate due = dueDate(issued, member);
        long late = Math.max(0, ChronoUnit.DAYS.between(due, returned));
        BigDecimal fine = item.perDay.multiply(BigDecimal.valueOf(late)).min(item.cap).setScale(2, RoundingMode.HALF_UP);
        System.out.println(title + " [" + item + ", " + member + "]");
        System.out.println("  issued " + issued.format(F) + ", due " + due.format(F) + ", returned " + returned.format(F));
        System.out.println("  " + (late == 0 ? "on time - no fine" : late + " day(s) late x Rs. " + item.perDay + " = Rs. " + fine + (fine.compareTo(item.cap) == 0 ? " (capped)" : "")));
    }

    public static void main(String[] args) {
        returnItem("Head First Java", ItemType.BOOK, MemberType.STUDENT, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 14));
        returnItem("Java: The Complete Reference", ItemType.REFERENCE, MemberType.STUDENT, LocalDate.of(2026, 12, 11), LocalDate.of(2027, 1, 5));
        returnItem("Lab video lectures", ItemType.DVD, MemberType.ALUMNI, LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 31));
        returnItem("Design Patterns", ItemType.BOOK, MemberType.FACULTY, LocalDate.of(2026, 11, 27), LocalDate.of(2027, 1, 30));
        returnItem("Data Structures", ItemType.BOOK, MemberType.STUDENT, LocalDate.of(2026, 9, 1), LocalDate.of(2027, 3, 1));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P08_LibraryFineCalculator
--------------------------------------------------------------------------------
Head First Java [BOOK, STUDENT]
  issued 01 Dec 2026 (Tue), due 15 Dec 2026 (Tue), returned 14 Dec 2026 (Mon)
  on time - no fine
Java: The Complete Reference [REFERENCE, STUDENT]
  issued 11 Dec 2026 (Fri), due 26 Dec 2026 (Sat), returned 05 Jan 2027 (Tue)
  10 day(s) late x Rs. 10.00 = Rs. 100.00
Lab video lectures [DVD, ALUMNI]
  issued 18 Dec 2026 (Fri), due 26 Dec 2026 (Sat), returned 31 Dec 2026 (Thu)
  5 day(s) late x Rs. 5.50 = Rs. 27.50
Design Patterns [BOOK, FACULTY]
  issued 27 Nov 2026 (Fri), due 27 Jan 2027 (Wed), returned 30 Jan 2027 (Sat)
  3 day(s) late x Rs. 2.00 = Rs. 6.00
Data Structures [BOOK, STUDENT]
  issued 01 Sep 2026 (Tue), due 15 Sep 2026 (Tue), returned 01 Mar 2027 (Mon)
  167 day(s) late x Rs. 2.00 = Rs. 200.00 (capped)
*/
