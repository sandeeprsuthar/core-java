package unit02;

/**
 * P08 - Lab experiment 2: programs using COMMAND-LINE ARGUMENTS.
 * Values typed after the class name arrive in main(String[] args) as Strings.
 *
 *   java unit02.P08_CommandLineArguments 25 * 4
 *   java unit02.P08_CommandLineArguments 12 45 7 x 30
 *
 * In IntelliJ: Run > Edit Configurations > Program arguments.
 * In NetBeans: right-click project > Properties > Run > Arguments.
 *
 * Sample args : 12 45 7 x 30
 *
 * @author sandeeprsuthar
 */
public class P08_CommandLineArguments {

    public static void main(String[] args) {
        System.out.println("Number of arguments: " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("  args[" + i + "] = \"" + args[i] + "\"");
        }
        if (args.length == 0) {
            System.out.println("Usage: java unit02.P08_CommandLineArguments <numbers...>   or   <a> <op> <b>");
            return;
        }

        // 1) Calculator mode: exactly 3 arguments like  25 * 4
        if (args.length == 3 && args[1].matches("[+\\-*/%x]")) {
            double a = Double.parseDouble(args[0]), b = Double.parseDouble(args[2]);
            double r;
            switch (args[1]) {
                case "+": r = a + b; break;
                case "-": r = a - b; break;
                case "*": case "x": r = a * b; break;
                case "/": r = a / b; break;
                default: r = a % b;
            }
            System.out.println(args[0] + " " + args[1] + " " + args[2] + " = " + r);
            return;
        }

        // 2) Statistics mode: every argument should be a number; bad ones are reported and skipped
        int count = 0;
        double sum = 0, min = Double.MAX_VALUE, max = -Double.MAX_VALUE;
        for (String a : args) {
            try {
                double v = Double.parseDouble(a);           // String -> number
                sum += v; count++;
                min = Math.min(min, v); max = Math.max(max, v);
            } catch (NumberFormatException e) {
                System.out.println("  Skipping '" + a + "' - not a number");
            }
        }
        if (count > 0) {
            System.out.printf("Numbers: %d, sum = %.1f, average = %.2f, min = %.1f, max = %.1f%n", count, sum, sum / count, min, max);
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P08_CommandLineArguments 12 45 7 x 30
--------------------------------------------------------------------------------
Number of arguments: 5
  args[0] = "12"
  args[1] = "45"
  args[2] = "7"
  args[3] = "x"
  args[4] = "30"
  Skipping 'x' - not a number
Numbers: 4, sum = 94.0, average = 23.50, min = 7.0, max = 45.0
*/
