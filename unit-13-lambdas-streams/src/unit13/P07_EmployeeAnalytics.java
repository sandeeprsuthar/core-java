package unit13;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * P07 - Real world: an HR analytics dashboard written with streams, lambdas and method references.
 * Every report is one stream pipeline instead of loops with temporary variables.
 *
 * @author sandeeprsuthar
 */
public class P07_EmployeeAnalytics {

    static class Employee {
        final String name, dept, city; final double salary; final int experience; final double rating;
        Employee(String name, String dept, String city, double salary, int experience, double rating) {
            this.name = name; this.dept = dept; this.city = city; this.salary = salary; this.experience = experience; this.rating = rating;
        }
        String getName() { return name; }
        String getDept() { return dept; }
        double getSalary() { return salary; }
        int getExperience() { return experience; }
        double getRating() { return rating; }
    }

    public static void main(String[] args) {
        List<Employee> emp = Arrays.asList(
            new Employee("Aarav", "Engineering", "Ahmedabad", 1450000, 6, 4.5), new Employee("Diya", "Engineering", "Pune", 980000, 3, 4.8),
            new Employee("Kabir", "Sales", "Mumbai", 720000, 4, 3.9), new Employee("Meera", "HR", "Ahmedabad", 650000, 8, 4.2),
            new Employee("Rohan", "Engineering", "Ahmedabad", 2100000, 11, 4.1), new Employee("Sara", "Sales", "Pune", 830000, 5, 4.6),
            new Employee("Tanvi", "Finance", "Mumbai", 1150000, 7, 4.4), new Employee("Vivek", "HR", "Pune", 540000, 2, 3.5),
            new Employee("Zara", "Finance", "Ahmedabad", 1320000, 9, 4.7));

        System.out.println("1) Headcount and average salary per department:");
        Map<String, Long> headcount = emp.stream().collect(Collectors.groupingBy(Employee::getDept, TreeMap::new, Collectors.counting()));
        Map<String, Double> avg = emp.stream().collect(Collectors.groupingBy(Employee::getDept, TreeMap::new, Collectors.averagingDouble(Employee::getSalary)));
        headcount.forEach((d, c) -> System.out.printf("   %-12s %d people, avg Rs. %,.0f%n", d, c, avg.get(d)));

        System.out.println("2) Top 3 earners:");
        emp.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3)
           .forEach(e -> System.out.printf("   %-6s Rs. %,.0f%n", e.name, e.salary));

        System.out.println("3) Highest-rated employee in each department:");
        Map<String, Optional<Employee>> best = emp.stream().collect(Collectors.groupingBy(Employee::getDept, TreeMap::new, Collectors.maxBy(Comparator.comparingDouble(Employee::getRating))));
        best.forEach((d, e) -> System.out.println("   " + d + ": " + e.map(x -> x.name + " (" + x.rating + ")").orElse("-")));

        System.out.println("4) Promotion list (rating >= 4.4 and 5+ years):");
        System.out.println("   " + emp.stream().filter(e -> e.rating >= 4.4 && e.experience >= 5).map(Employee::getName).sorted().collect(Collectors.joining(", ")));

        System.out.println("5) 10% raise budget for rating >= 4.5:");
        double budget = emp.stream().filter(e -> e.rating >= 4.5).mapToDouble(e -> e.salary * 0.10).sum();
        System.out.printf("   Rs. %,.0f%n", budget);

        System.out.println("6) Experience bands:");
        Map<String, List<String>> bands = emp.stream().collect(Collectors.groupingBy(
                e -> e.experience < 4 ? "0-3 yrs" : e.experience < 8 ? "4-7 yrs" : "8+ yrs", TreeMap::new,
                Collectors.mapping(Employee::getName, Collectors.toList())));
        bands.forEach((b, names) -> System.out.println("   " + b + ": " + names));

        System.out.println("7) Ahmedabad payroll share: " + String.format("%.1f%%",
                emp.stream().filter(e -> e.city.equals("Ahmedabad")).mapToDouble(Employee::getSalary).sum() * 100
                        / emp.stream().mapToDouble(Employee::getSalary).sum()));
        System.out.println("8) Anyone below Rs. 5,00,000? " + emp.stream().anyMatch(e -> e.salary < 500000)
                + "; everyone rated above 3? " + emp.stream().allMatch(e -> e.rating > 3));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P07_EmployeeAnalytics
--------------------------------------------------------------------------------
1) Headcount and average salary per department:
   Engineering  3 people, avg Rs. 1,510,000
   Finance      2 people, avg Rs. 1,235,000
   HR           2 people, avg Rs. 595,000
   Sales        2 people, avg Rs. 775,000
2) Top 3 earners:
   Rohan  Rs. 2,100,000
   Aarav  Rs. 1,450,000
   Zara   Rs. 1,320,000
3) Highest-rated employee in each department:
   Engineering: Diya (4.8)
   Finance: Zara (4.7)
   HR: Meera (4.2)
   Sales: Sara (4.6)
4) Promotion list (rating >= 4.4 and 5+ years):
   Aarav, Sara, Tanvi, Zara
5) 10% raise budget for rating >= 4.5:
   Rs. 458,000
6) Experience bands:
   0-3 yrs: [Diya, Vivek]
   4-7 yrs: [Aarav, Kabir, Sara, Tanvi]
   8+ yrs: [Meera, Rohan, Zara]
7) Ahmedabad payroll share: 56.7%
8) Anyone below Rs. 5,00,000? false; everyone rated above 3? true
*/
