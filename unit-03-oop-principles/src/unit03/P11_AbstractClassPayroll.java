package unit03;

/**
 * P11 - Abstract classes and abstract methods: a payroll system.
 *   - abstract class: cannot be instantiated; may have fields, constructors and normal methods
 *   - abstract method: no body; every concrete subclass MUST implement it
 *   - template method: payslip() is written once and calls the abstract monthlyPay()
 *
 * @author sandeeprsuthar
 */
public class P11_AbstractClassPayroll {

    static abstract class Employee {
        private static int nextId = 1;
        protected final int id;
        protected final String name;

        Employee(String name) { this.id = nextId++; this.name = name; }

        abstract double monthlyPay();                 // each type calculates differently
        abstract String type();

        /** Concrete method shared by all - uses the abstract methods (template method pattern). */
        final String payslip() {
            double gross = monthlyPay();
            double tax = gross > 50000 ? gross * 0.10 : 0;
            return String.format("#%d %-8s %-10s gross %9.2f  tax %8.2f  net %9.2f", id, name, type(), gross, tax, gross - tax);
        }
    }

    static class FullTime extends Employee {
        private final double annualCtc;
        FullTime(String name, double annualCtc) { super(name); this.annualCtc = annualCtc; }
        double monthlyPay() { return annualCtc / 12; }
        String type() { return "Full-time"; }
    }

    static class PartTime extends Employee {
        private final int hours; private final double rate;
        PartTime(String name, int hours, double rate) { super(name); this.hours = hours; this.rate = rate; }
        double monthlyPay() { return hours * rate; }
        String type() { return "Part-time"; }
    }

    static class SalesPerson extends FullTime {
        private final double sales;
        SalesPerson(String name, double ctc, double sales) { super(name, ctc); this.sales = sales; }
        @Override double monthlyPay() { return super.monthlyPay() + sales * 0.02; }    // 2% commission
        @Override String type() { return "Sales"; }
    }

    static class Intern extends Employee {
        Intern(String name) { super(name); }
        double monthlyPay() { return 15000; }
        String type() { return "Intern"; }
    }

    public static void main(String[] args) {
        // Employee e = new Employee("x");   // ERROR: Employee is abstract; cannot be instantiated
        Employee[] staff = {
            new FullTime("Sandeep", 960000),
            new PartTime("Ritu", 80, 450),
            new SalesPerson("Manav", 540000, 1250000),
            new Intern("Jay")
        };
        double total = 0;
        System.out.println("Payroll for December");
        for (Employee e : staff) {
            System.out.println("  " + e.payslip());
            total += e.monthlyPay();
        }
        System.out.printf("Total salary cost: Rs. %.2f%n", total);
        System.out.println("Adding a new employee type means one new class - payslip() does not change.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P11_AbstractClassPayroll
--------------------------------------------------------------------------------
Payroll for December
  #1 Sandeep  Full-time  gross  80000.00  tax  8000.00  net  72000.00
  #2 Ritu     Part-time  gross  36000.00  tax     0.00  net  36000.00
  #3 Manav    Sales      gross  70000.00  tax  7000.00  net  63000.00
  #4 Jay      Intern     gross  15000.00  tax     0.00  net  15000.00
Total salary cost: Rs. 201000.00
Adding a new employee type means one new class - payslip() does not change.
*/
