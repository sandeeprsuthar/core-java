package unit08;

/**
 * The calculator's logic, kept separate from the screen so both P11 (GridLayout) and P13 (GridBagLayout)
 * reuse it. Handles digits, decimal point, + - x / %, =, C (clear), backspace and +/-.
 *
 * @author sandeeprsuthar
 */
public class CalculatorEngine {

    private String display = "0";
    private double stored;
    private String pendingOp;
    private boolean startNew = true;

    public String press(String key) {
        switch (key) {
            case "C": display = "0"; stored = 0; pendingOp = null; startNew = true; break;
            case "<-": display = display.length() > 1 ? display.substring(0, display.length() - 1) : "0"; break;
            case "+/-": if (!display.equals("0")) display = display.startsWith("-") ? display.substring(1) : "-" + display; break;
            case ".": if (startNew) { display = "0."; startNew = false; } else if (!display.contains(".")) display += "."; break;
            case "+": case "-": case "x": case "/": case "%":
                if (pendingOp != null && !startNew) calculate();
                stored = Double.parseDouble(display);
                pendingOp = key;
                startNew = true;
                break;
            case "=":
                if (pendingOp != null) calculate();
                pendingOp = null;
                startNew = true;
                break;
            default:                                            // a digit
                if (display.equals("Error")) display = "0";
                display = startNew || display.equals("0") ? key : display + key;
                startNew = false;
        }
        return display;
    }

    private void calculate() {
        double current = Double.parseDouble(display), result;
        switch (pendingOp) {
            case "+": result = stored + current; break;
            case "-": result = stored - current; break;
            case "x": result = stored * current; break;
            case "%": result = stored * current / 100; break;
            default:
                if (current == 0) { display = "Error"; return; }
                result = stored / current;
        }
        display = format(result);
        stored = result;
    }

    static String format(double v) {
        if (v == Math.rint(v) && Math.abs(v) < 1e15) return String.valueOf((long) v);
        String s = String.format("%.10f", v).replaceAll("0+$", "");
        return s.endsWith(".") ? s.substring(0, s.length() - 1) : s;
    }

    public String getDisplay() { return display; }
}
