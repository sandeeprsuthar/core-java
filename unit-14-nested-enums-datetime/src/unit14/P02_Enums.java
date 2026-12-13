package unit14;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

/**
 * P02 - Enums: a fixed set of named constants that is type-safe (better than int or String constants).
 * Enums can have fields, constructors, methods, and even a different method body per constant.
 * values(), valueOf(), ordinal(), name(), switch on enums, EnumSet and EnumMap.
 *
 * @author sandeeprsuthar
 */
public class P02_Enums {

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN;
        boolean isWeekend() { return this == SAT || this == SUN; }
    }

    /** An enum with fields and a constructor: Indian coins and notes. */
    enum Currency {
        ONE(1), TWO(2), FIVE(5), TEN(10), TWENTY(20), FIFTY(50), HUNDRED(100), TWO_HUNDRED(200), FIVE_HUNDRED(500);
        final int value;
        Currency(int value) { this.value = value; }
    }

    /** Each constant overrides an abstract method: a calculator operation. */
    enum Operation {
        ADD("+") { double apply(double a, double b) { return a + b; } },
        SUBTRACT("-") { double apply(double a, double b) { return a - b; } },
        MULTIPLY("x") { double apply(double a, double b) { return a * b; } },
        DIVIDE("/") { double apply(double a, double b) { return a / b; } };
        final String symbol;
        Operation(String s) { symbol = s; }
        abstract double apply(double a, double b);
    }

    public static void main(String[] args) {
        for (Day d : Day.values()) System.out.print(d + "(" + d.ordinal() + ")" + (d.isWeekend() ? "*" : "") + " ");
        System.out.println(" <- * = weekend");
        Day today = Day.valueOf("FRI");
        switch (today) {
            case SAT: case SUN: System.out.println(today + ": holiday"); break;
            case FRI: System.out.println(today + ": last working day - lab submission!"); break;
            default: System.out.println(today + ": lectures");
        }
        try {
            Day.valueOf("FUNDAY");
        } catch (IllegalArgumentException e) {
            System.out.println("Day.valueOf(\"FUNDAY\") -> IllegalArgumentException (only real constants exist)");
        }

        System.out.println("\nChange for Rs. 1,788 using the fewest notes/coins (greedy over enum values):");
        int amount = 1788;
        Currency[] all = Currency.values();
        for (int i = all.length - 1; i >= 0; i--) {
            int count = amount / all[i].value;
            if (count > 0) { System.out.println("  " + count + " x Rs. " + all[i].value); amount %= all[i].value; }
        }

        System.out.println("\nEnum constants with their own behaviour:");
        for (Operation op : Operation.values()) System.out.printf("  12 %s 4 = %.1f%n", op.symbol, op.apply(12, 4));

        EnumSet<Day> labDays = EnumSet.of(Day.TUE, Day.THU);
        EnumSet<Day> workingDays = EnumSet.range(Day.MON, Day.FRI);
        System.out.println("\nEnumSet: lab days " + labDays + ", working days " + workingDays + ", free working days " + EnumSet.complementOf(EnumSet.of(Day.SAT, Day.SUN, Day.TUE, Day.THU)));

        Map<Day, String> timetable = new EnumMap<>(Day.class);
        timetable.put(Day.WED, "OOP Java");
        timetable.put(Day.MON, "DBMS");
        timetable.put(Day.FRI, "Java Lab");
        System.out.println("EnumMap keeps the enum order: " + timetable);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P02_Enums
--------------------------------------------------------------------------------
MON(0) TUE(1) WED(2) THU(3) FRI(4) SAT(5)* SUN(6)*  <- * = weekend
FRI: last working day - lab submission!
Day.valueOf("FUNDAY") -> IllegalArgumentException (only real constants exist)

Change for Rs. 1,788 using the fewest notes/coins (greedy over enum values):
  3 x Rs. 500
  1 x Rs. 200
  1 x Rs. 50
  1 x Rs. 20
  1 x Rs. 10
  1 x Rs. 5
  1 x Rs. 2
  1 x Rs. 1

Enum constants with their own behaviour:
  12 + 4 = 16.0
  12 - 4 = 8.0
  12 x 4 = 48.0
  12 / 4 = 3.0

EnumSet: lab days [TUE, THU], working days [MON, TUE, WED, THU, FRI], free working days [MON, WED, FRI]
EnumMap keeps the enum order: {MON=DBMS, WED=OOP Java, FRI=Java Lab}
*/
