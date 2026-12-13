package unit01;

/**
 * P12 - Real world: monthly salary slip.
 * Brings unit 1 together: variables of several types, final constants, expressions, casting,
 * and formatted output.
 *
 * @author sandeeprsuthar
 */
public class P12_SalarySlip {

    // Constants (final): percentages used by the payroll department
    static final double HRA_PERCENT = 24;          // house rent allowance on basic
    static final double DA_PERCENT = 46;           // dearness allowance on basic
    static final double PF_PERCENT = 12;           // provident fund deducted from basic
    static final int PROFESSIONAL_TAX = 200;

    public static void main(String[] args) {
        String name = "Sandeep Suthar";
        int empId = 1024;
        char grade = 'B';
        double basic = 45600;
        int workingDays = 26, presentDays = 24;
        boolean metroCity = true;

        double payableBasic = basic * presentDays / workingDays;       // salary for days present
        double hra = payableBasic * (metroCity ? HRA_PERCENT : HRA_PERCENT / 2) / 100;
        double da = payableBasic * DA_PERCENT / 100;
        double gross = payableBasic + hra + da;
        double pf = payableBasic * PF_PERCENT / 100;
        double net = gross - pf - PROFESSIONAL_TAX;

        System.out.println("==================== SALARY SLIP ====================");
        System.out.printf("Employee : %s (ID %d, Grade %c)%n", name, empId, grade);
        System.out.printf("Attendance: %d of %d days%n", presentDays, workingDays);
        System.out.println("-----------------------------------------------------");
        System.out.printf("%-28s %12.2f%n", "Basic (pro-rata)", payableBasic);
        System.out.printf("%-28s %12.2f%n", "HRA " + (int) HRA_PERCENT + "%", hra);
        System.out.printf("%-28s %12.2f%n", "DA " + (int) DA_PERCENT + "%", da);
        System.out.printf("%-28s %12.2f%n", "GROSS", gross);
        System.out.printf("%-28s %12.2f%n", "PF " + (int) PF_PERCENT + "%", -pf);
        System.out.printf("%-28s %12.2f%n", "Professional tax", (double) -PROFESSIONAL_TAX);
        System.out.println("-----------------------------------------------------");
        System.out.printf("%-28s %12d%n", "NET PAY (rounded, Rs.)", Math.round(net));
        System.out.printf("Deductions are %.1f%% of gross%n", (pf + PROFESSIONAL_TAX) * 100 / gross);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P12_SalarySlip
--------------------------------------------------------------------------------
==================== SALARY SLIP ====================
Employee : Sandeep Suthar (ID 1024, Grade B)
Attendance: 24 of 26 days
-----------------------------------------------------
Basic (pro-rata)                 42092.31
HRA 24%                          10102.15
DA 46%                           19362.46
GROSS                            71556.92
PF 12%                           -5051.08
Professional tax                  -200.00
-----------------------------------------------------
NET PAY (rounded, Rs.)              66306
Deductions are 7.3% of gross
*/
