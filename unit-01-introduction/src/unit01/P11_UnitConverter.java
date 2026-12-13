package unit01;

/**
 * P11 - Real world: unit converter. Practises double arithmetic, casting and rounding.
 *
 * @author sandeeprsuthar
 */
public class P11_UnitConverter {

    static final double KM_PER_MILE = 1.609344;
    static final double KG_PER_POUND = 0.45359237;
    static final double CM_PER_INCH = 2.54;

    public static void main(String[] args) {
        System.out.println("Temperature");
        double[] celsius = {-40, 0, 37, 100};
        for (double c : celsius) {
            double f = c * 9 / 5 + 32;
            System.out.printf("  %6.1f C = %6.1f F%n", c, f);
        }

        System.out.println("\nDistance and weight");
        double marathonKm = 42.195;
        System.out.printf("  Marathon %.3f km = %.2f miles%n", marathonKm, marathonKm / KM_PER_MILE);
        System.out.printf("  70 kg = %.1f pounds%n", 70 / KG_PER_POUND);

        System.out.println("\nHeight 172 cm in feet and inches");
        double totalInches = 172 / CM_PER_INCH;
        int feet = (int) (totalInches / 12);                 // cast drops the fraction
        double inches = totalInches - feet * 12;
        System.out.printf("  %d ft %.1f in%n", feet, inches);

        System.out.println("\nTime: 100000 seconds");
        long seconds = 100000;
        long days = seconds / 86400, hours = seconds % 86400 / 3600, minutes = seconds % 3600 / 60, secs = seconds % 60;
        System.out.println("  " + days + " day " + hours + " h " + minutes + " min " + secs + " s");

        System.out.println("\nData size: 3,500,000,000 bytes");
        long bytes = 3_500_000_000L;                        // underscores make long literals readable (Java 7+)
        System.out.printf("  = %.2f GB (1000^3)  or  %.2f GiB (1024^3)%n", bytes / 1e9, bytes / Math.pow(1024, 3));

        System.out.println("\nBMI for 68 kg, 1.72 m");
        double bmi = 68 / (1.72 * 1.72);
        System.out.println("  BMI = " + Math.round(bmi * 10) / 10.0 + " (round to 1 decimal with Math.round(x * 10) / 10.0)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P11_UnitConverter
--------------------------------------------------------------------------------
Temperature
   -40.0 C =  -40.0 F
     0.0 C =   32.0 F
    37.0 C =   98.6 F
   100.0 C =  212.0 F

Distance and weight
  Marathon 42.195 km = 26.22 miles
  70 kg = 154.3 pounds

Height 172 cm in feet and inches
  5 ft 7.7 in

Time: 100000 seconds
  1 day 3 h 46 min 40 s

Data size: 3,500,000,000 bytes
  = 3.50 GB (1000^3)  or  3.26 GiB (1024^3)

BMI for 68 kg, 1.72 m
  BMI = 23.0 (round to 1 decimal with Math.round(x * 10) / 10.0)
*/
