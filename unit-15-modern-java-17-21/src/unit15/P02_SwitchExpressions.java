package unit15;

import java.time.DayOfWeek;

/**
 * P02 - Switch expressions (Java 14): switch can RETURN a value, uses arrows (no fall-through, no break),
 * several labels per case, and 'yield' for multi-statement blocks. The compiler checks that enums are
 * fully covered.
 *
 * @author sandeeprsuthar
 */
public class P02_SwitchExpressions {

    enum Plan { FREE, STUDENT, PRO, ENTERPRISE }

    public static void main(String[] args) {
        for (DayOfWeek d : DayOfWeek.values()) {
            String type = switch (d) {                                  // returns a value
                case SATURDAY, SUNDAY -> "weekend";
                case FRIDAY -> "lab day";
                default -> "lecture day";
            };
            System.out.print(d.toString().substring(0, 3) + "=" + type + "  ");
        }
        System.out.println();

        for (Plan p : Plan.values()) {
            int price = switch (p) {                                    // no default needed: all enum constants covered
                case FREE -> 0;
                case STUDENT -> 99;
                case PRO -> 499;
                case ENTERPRISE -> {
                    int seats = 50;
                    yield seats * 399;                                  // 'yield' returns a value from a block
                }
            };
            System.out.printf("%-10s Rs. %,6d / month%n", p, price);
        }

        for (int marks : new int[]{95, 78, 61, 42, 15}) System.out.print(marks + "->" + grade(marks) + "  ");
        System.out.println();

        String cmd = "STATUS";
        String reply = switch (cmd.toLowerCase()) {
            case "start", "run" -> "Starting service";
            case "stop" -> "Stopping service";
            case "status" -> "Service is running";
            default -> throw new IllegalArgumentException("Unknown command " + cmd);
        };
        System.out.println("command " + cmd + " -> " + reply);
        System.out.println("Old switch statements still work; the new form is shorter and has no accidental fall-through.");
    }

    static String grade(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "O";
            case 8 -> "A+";
            case 7 -> "A";
            case 6 -> "B";
            case 5, 4 -> "C";
            default -> "F";
        };
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit15.P02_SwitchExpressions
--------------------------------------------------------------------------------
MON=lecture day  TUE=lecture day  WED=lecture day  THU=lecture day  FRI=lab day  SAT=weekend  SUN=weekend  
FREE       Rs.      0 / month
STUDENT    Rs.     99 / month
PRO        Rs.    499 / month
ENTERPRISE Rs. 19,950 / month
95->O  78->A  61->B  42->C  15->F  
command STATUS -> Service is running
Old switch statements still work; the new form is shorter and has no accidental fall-through.
*/
