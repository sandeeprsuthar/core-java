package unit02;

/**
 * P01 - Decision making: if, if-else, else-if ladder, nested if, switch (int and String), ternary.
 *
 * @author sandeeprsuthar
 */
public class P01_IfElseAndSwitch {

    public static void main(String[] args) {
        System.out.println("1) else-if ladder: marks -> grade");
        int[] marks = {95, 82, 67, 45, 31};
        for (int m : marks) {
            String grade;
            if (m >= 90) grade = "O";
            else if (m >= 75) grade = "A";
            else if (m >= 60) grade = "B";
            else if (m >= 40) grade = "C";
            else grade = "F";
            System.out.println("   " + m + " -> " + grade);
        }

        System.out.println("\n2) Nested if: can this person vote?");
        int age = 19;
        boolean citizen = true, registered = false;
        if (age >= 18) {
            if (citizen) {
                System.out.println("   Eligible" + (registered ? " and registered" : ", but must register first"));
            } else {
                System.out.println("   Not a citizen");
            }
        } else {
            System.out.println("   Too young");
        }

        System.out.println("\n3) switch on int with fall-through: days in a month (2024)");
        for (int month = 1; month <= 12; month += 3) {
            int days;
            switch (month) {
                case 2: days = 29; break;                   // leap year 2024
                case 4: case 6: case 9: case 11: days = 30; break;  // several cases share code
                default: days = 31;
            }
            System.out.println("   Month " + month + " has " + days + " days");
        }

        System.out.println("\n4) switch on String (Java 7+): delivery charge by city");
        String[] cities = {"Nadiad", "Ahmedabad", "Mumbai", "Delhi"};
        for (String city : cities) {
            int charge;
            switch (city) {
                case "Nadiad": charge = 0; break;
                case "Ahmedabad":
                case "Vadodara": charge = 40; break;
                case "Mumbai": charge = 80; break;
                default: charge = 120;
            }
            System.out.println("   " + city + ": Rs. " + charge);
        }

        System.out.println("\n5) Ternary operator: condition ? valueIfTrue : valueIfFalse");
        int n = 7;
        System.out.println("   " + n + " is " + (n % 2 == 0 ? "even" : "odd"));
        int a = 14, b = 9, c = 21;
        int max = a > b ? (a > c ? a : c) : (b > c ? b : c);
        System.out.println("   Largest of 14, 9, 21 = " + max);

        System.out.println("\n6) Leap year rule with logical operators");
        for (int year : new int[]{1900, 2000, 2024, 2026}) {
            boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
            System.out.println("   " + year + (leap ? " is" : " is not") + " a leap year");
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P01_IfElseAndSwitch
--------------------------------------------------------------------------------
1) else-if ladder: marks -> grade
   95 -> O
   82 -> A
   67 -> B
   45 -> C
   31 -> F

2) Nested if: can this person vote?
   Eligible, but must register first

3) switch on int with fall-through: days in a month (2024)
   Month 1 has 31 days
   Month 4 has 30 days
   Month 7 has 31 days
   Month 10 has 31 days

4) switch on String (Java 7+): delivery charge by city
   Nadiad: Rs. 0
   Ahmedabad: Rs. 40
   Mumbai: Rs. 80
   Delhi: Rs. 120

5) Ternary operator: condition ? valueIfTrue : valueIfFalse
   7 is odd
   Largest of 14, 9, 21 = 21

6) Leap year rule with logical operators
   1900 is not a leap year
   2000 is a leap year
   2024 is a leap year
   2026 is not a leap year
*/
