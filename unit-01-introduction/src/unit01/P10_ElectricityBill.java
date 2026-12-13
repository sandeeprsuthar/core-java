package unit01;

/**
 * P10 - Real world: electricity bill with slab rates.
 * Uses constants, arithmetic expressions, Math.min/max and casting - no if-else needed.
 *
 *   Units 0-100   : Rs. 3.50 per unit
 *   Units 101-250 : Rs. 5.25 per unit
 *   Above 250     : Rs. 7.10 per unit
 *   Fixed charge Rs. 60, electricity duty 15% on energy charge
 *
 * @author sandeeprsuthar
 */
public class P10_ElectricityBill {

    static final double RATE1 = 3.50, RATE2 = 5.25, RATE3 = 7.10;
    static final double FIXED_CHARGE = 60, DUTY_PERCENT = 15;

    public static void main(String[] args) {
        int[] readings = {75, 180, 420};
        for (int units : readings) printBill(units);
    }

    static void printBill(int units) {
        int slab1 = Math.min(units, 100);                         // first 100 units
        int slab2 = Math.max(0, Math.min(units, 250) - 100);      // next 150 units
        int slab3 = Math.max(0, units - 250);                     // the rest

        double energy = slab1 * RATE1 + slab2 * RATE2 + slab3 * RATE3;
        double duty = energy * DUTY_PERCENT / 100;
        double total = energy + duty + FIXED_CHARGE;
        long rounded = Math.round(total);                         // bills are rounded to the nearest rupee

        System.out.println("------------- Units consumed: " + units + " -------------");
        System.out.printf("  %3d units x %.2f = %8.2f%n", slab1, RATE1, slab1 * RATE1);
        System.out.printf("  %3d units x %.2f = %8.2f%n", slab2, RATE2, slab2 * RATE2);
        System.out.printf("  %3d units x %.2f = %8.2f%n", slab3, RATE3, slab3 * RATE3);
        System.out.printf("  Energy charge          %8.2f%n", energy);
        System.out.printf("  Duty (15%%)             %8.2f%n", duty);
        System.out.printf("  Fixed charge           %8.2f%n", FIXED_CHARGE);
        System.out.printf("  Total payable (rounded) Rs. %d%n", rounded);
        System.out.printf("  Average cost per unit   Rs. %.2f%n%n", total / units);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P10_ElectricityBill
--------------------------------------------------------------------------------
------------- Units consumed: 75 -------------
   75 units x 3.50 =   262.50
    0 units x 5.25 =     0.00
    0 units x 7.10 =     0.00
  Energy charge            262.50
  Duty (15%)                39.38
  Fixed charge              60.00
  Total payable (rounded) Rs. 362
  Average cost per unit   Rs. 4.83

------------- Units consumed: 180 -------------
  100 units x 3.50 =   350.00
   80 units x 5.25 =   420.00
    0 units x 7.10 =     0.00
  Energy charge            770.00
  Duty (15%)               115.50
  Fixed charge              60.00
  Total payable (rounded) Rs. 946
  Average cost per unit   Rs. 5.25

------------- Units consumed: 420 -------------
  100 units x 3.50 =   350.00
  150 units x 5.25 =   787.50
  170 units x 7.10 =  1207.00
  Energy charge           2344.50
  Duty (15%)               351.68
  Fixed charge              60.00
  Total payable (rounded) Rs. 2756
  Average cost per unit   Rs. 6.56
*/
