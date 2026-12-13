package unit03;

/**
 * P03 - Encapsulation: keep fields private and expose controlled access through methods.
 * Setters validate data, getters can compute values, and some fields are read-only.
 *
 * @author sandeeprsuthar
 */
public class P03_Encapsulation {

    static class Employee {
        private final String empId;          // read-only: no setter
        private String name;
        private String email;
        private double monthlySalary;
        private int leavesTaken;

        Employee(String empId, String name, double monthlySalary) {
            this.empId = empId;
            setName(name);
            setMonthlySalary(monthlySalary);
        }

        public String getEmpId() { return empId; }
        public String getName() { return name; }
        public double getMonthlySalary() { return monthlySalary; }
        public double getAnnualSalary() { return monthlySalary * 12; }   // computed, not stored
        public String getEmail() { return email == null ? "(not set)" : email; }

        public void setName(String name) {
            if (name == null || name.trim().length() < 2) throw new IllegalArgumentException("Name too short");
            this.name = name.trim();
        }

        public void setEmail(String email) {
            if (!email.matches("[\\w.]+@[\\w.]+\\.[a-z]{2,}")) throw new IllegalArgumentException("Invalid email: " + email);
            this.email = email.toLowerCase();
        }

        public void setMonthlySalary(double salary) {
            if (salary < 15000) throw new IllegalArgumentException("Salary below minimum wage: " + salary);
            this.monthlySalary = salary;
        }

        /** Business rule kept inside the class: max 12 leaves a year. */
        public boolean applyLeave(int days) {
            if (days <= 0 || leavesTaken + days > 12) return false;
            leavesTaken += days;
            return true;
        }

        public int getLeavesLeft() { return 12 - leavesTaken; }
    }

    public static void main(String[] args) {
        Employee e = new Employee("E101", "Sandeep", 52000);
        e.setEmail("Sandeep.S@Company.com");
        System.out.println(e.getEmpId() + " " + e.getName() + " " + e.getEmail());
        System.out.println("Annual salary (computed): " + e.getAnnualSalary());

        String[] badEmails = {"sandeep@", "no-at-sign.com"};
        for (String bad : badEmails) {
            try { e.setEmail(bad); } catch (IllegalArgumentException ex) { System.out.println("Rejected -> " + ex.getMessage()); }
        }
        try { e.setMonthlySalary(5000); } catch (IllegalArgumentException ex) { System.out.println("Rejected -> " + ex.getMessage()); }
        System.out.println("Salary unchanged: " + e.getMonthlySalary());

        System.out.println("Leave 5 days: " + e.applyLeave(5) + ", leave 9 days: " + e.applyLeave(9) + ", leaves left: " + e.getLeavesLeft());
        // e.monthlySalary = -1;   // would not compile: monthlySalary has private access
        System.out.println("\nBenefits: data is always valid, rules live in one place, and the inside can change without breaking users.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P03_Encapsulation
--------------------------------------------------------------------------------
E101 Sandeep sandeep.s@company.com
Annual salary (computed): 624000.0
Rejected -> Invalid email: sandeep@
Rejected -> Invalid email: no-at-sign.com
Rejected -> Salary below minimum wage: 5000.0
Salary unchanged: 52000.0
Leave 5 days: true, leave 9 days: false, leaves left: 7

Benefits: data is always valid, rules live in one place, and the inside can change without breaking users.
*/
