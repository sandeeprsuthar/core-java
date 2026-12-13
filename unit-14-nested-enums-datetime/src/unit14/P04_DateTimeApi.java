package unit14;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/**
 * P04 - The java.time API (Java 8): immutable, clear date and time classes.
 *   LocalDate (date), LocalTime (time), LocalDateTime (both), ZonedDateTime (with time zone)
 *   Period (years/months/days), Duration (hours/minutes/seconds), ChronoUnit.DAYS.between
 *   DateTimeFormatter for parsing and printing
 * Fixed dates are used so the output is the same on every run.
 *
 * @author sandeeprsuthar
 */
public class P04_DateTimeApi {

    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, Month.DECEMBER, 13);
        System.out.println("today            : " + today + " (" + today.getDayOfWeek() + ", day " + today.getDayOfYear() + " of the year)");
        System.out.println("+30 days         : " + today.plusDays(30) + ",  -1 month: " + today.minusMonths(1));
        System.out.println("leap year 2026?  : " + today.isLeapYear() + ", 2028? " + LocalDate.of(2028, 1, 1).isLeapYear());
        System.out.println("last day of month: " + today.with(TemporalAdjusters.lastDayOfMonth()));
        System.out.println("next Monday      : " + today.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));

        LocalDate birth = LocalDate.of(2004, 8, 15);
        Period age = Period.between(birth, today);
        System.out.println("\nAge on " + today + " for DOB " + birth + ": " + age.getYears() + " years " + age.getMonths() + " months " + age.getDays() + " days");
        LocalDate nextBirthday = birth.withYear(today.getYear());
        if (!nextBirthday.isAfter(today)) nextBirthday = nextBirthday.plusYears(1);
        System.out.println("Days to next birthday: " + ChronoUnit.DAYS.between(today, nextBirthday));

        LocalDate examStart = LocalDate.of(2027, 1, 18);
        System.out.println("Days left before exams on " + examStart + ": " + ChronoUnit.DAYS.between(today, examStart)
                + " (" + ChronoUnit.WEEKS.between(today, examStart) + " full weeks)");

        LocalTime lectureStart = LocalTime.of(9, 30), lectureEnd = LocalTime.of(11, 15);
        Duration lecture = Duration.between(lectureStart, lectureEnd);
        System.out.println("\nLecture " + lectureStart + "-" + lectureEnd + " lasts " + lecture.toMinutes() + " minutes (" + lecture + ")");
        System.out.println("Is 10:00 during the lecture? " + (LocalTime.of(10, 0).isAfter(lectureStart) && LocalTime.of(10, 0).isBefore(lectureEnd)));

        LocalDateTime checkIn = LocalDateTime.of(2026, 12, 13, 22, 45);
        LocalDateTime checkOut = checkIn.plusHours(14).plusMinutes(20);
        System.out.println("Hotel: check-in " + checkIn + ", check-out " + checkOut + ", stay " + Duration.between(checkIn, checkOut).toHours() + " hours");

        DateTimeFormatter indian = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter pretty = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy 'at' hh:mm a");
        System.out.println("\nFormatting: " + today.format(indian) + "  |  " + checkIn.format(pretty));
        LocalDate parsed = LocalDate.parse("26-01-2027", indian);
        System.out.println("Parsing \"26-01-2027\" -> " + parsed + " (" + parsed.getDayOfWeek() + ")");

        ZonedDateTime india = ZonedDateTime.of(LocalDateTime.of(2026, 12, 13, 19, 0), ZoneId.of("Asia/Kolkata"));
        System.out.println("\nWebinar 7:00 PM in India is:");
        for (String zone : new String[]{"Europe/London", "America/New_York", "Asia/Tokyo"})
            System.out.println("  " + String.format("%-17s", zone) + india.withZoneSameInstant(ZoneId.of(zone)).toLocalDateTime());
        System.out.println("LocalDate is immutable: today.plusDays(1) does not change 'today' -> " + today);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P04_DateTimeApi
--------------------------------------------------------------------------------
today            : 2026-12-13 (SUNDAY, day 347 of the year)
+30 days         : 2027-01-12,  -1 month: 2026-11-13
leap year 2026?  : false, 2028? true
last day of month: 2026-12-31
next Monday      : 2026-12-14

Age on 2026-12-13 for DOB 2004-08-15: 22 years 3 months 28 days
Days to next birthday: 245
Days left before exams on 2027-01-18: 36 (5 full weeks)

Lecture 09:30-11:15 lasts 105 minutes (PT1H45M)
Is 10:00 during the lecture? true
Hotel: check-in 2026-12-13T22:45, check-out 2026-12-14T13:05, stay 14 hours

Formatting: 13-12-2026  |  Sunday, 13 December 2026 at 10:45 PM
Parsing "26-01-2027" -> 2027-01-26 (TUESDAY)

Webinar 7:00 PM in India is:
  Europe/London    2026-12-13T13:30
  America/New_York 2026-12-13T08:30
  Asia/Tokyo       2026-12-13T22:30
LocalDate is immutable: today.plusDays(1) does not change 'today' -> 2026-12-13
*/
