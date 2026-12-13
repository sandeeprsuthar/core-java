package unit01;

/**
 * P02 - The 8 primitive data types: size, range, default values and literal forms.
 *
 * @author sandeeprsuthar
 */
public class P02_PrimitiveDataTypes {

    // Fields get default values; local variables do NOT (they must be assigned before use).
    static byte dByte; static short dShort; static int dInt; static long dLong;
    static float dFloat; static double dDouble; static char dChar; static boolean dBoolean;

    public static void main(String[] args) {
        System.out.printf("%-8s %-6s %-22s %-22s%n", "Type", "Bits", "Minimum", "Maximum");
        System.out.printf("%-8s %-6d %-22d %-22d%n", "byte", Byte.SIZE, Byte.MIN_VALUE, Byte.MAX_VALUE);
        System.out.printf("%-8s %-6d %-22d %-22d%n", "short", Short.SIZE, Short.MIN_VALUE, Short.MAX_VALUE);
        System.out.printf("%-8s %-6d %-22d %-22d%n", "int", Integer.SIZE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.printf("%-8s %-6d %-22d %-22d%n", "long", Long.SIZE, Long.MIN_VALUE, Long.MAX_VALUE);
        System.out.printf("%-8s %-6d %-22s %-22s%n", "float", Float.SIZE, Float.MIN_VALUE, Float.MAX_VALUE);
        System.out.printf("%-8s %-6d %-22s %-22s%n", "double", Double.SIZE, Double.MIN_VALUE, Double.MAX_VALUE);
        System.out.printf("%-8s %-6d %-22d %-22d%n", "char", Character.SIZE, (int) Character.MIN_VALUE, (int) Character.MAX_VALUE);
        System.out.printf("%-8s %-6s %-22s %-22s%n", "boolean", "1*", "false", "true");
        System.out.println("* boolean's size is not defined by the Java specification.\n");

        System.out.println("Default values of fields:");
        System.out.println("  byte=" + dByte + " short=" + dShort + " int=" + dInt + " long=" + dLong
                + " float=" + dFloat + " double=" + dDouble + " char=" + (int) dChar + " (\\u0000) boolean=" + dBoolean);

        System.out.println("\nLiteral forms:");
        int decimal = 255, binary = 0b1111_1111, octal = 0377, hex = 0xFF;
        long population = 1_428_627_663L;          // L suffix for long; _ for readability
        float price = 99.99f;                       // f suffix, otherwise 99.99 is a double
        double scientific = 6.022e23;
        char letter = 'A', unicode = 'अ', fromNumber = 66;   // अ = Devanagari letter A
        System.out.println("  255 as decimal/binary/octal/hex: " + decimal + ", " + binary + ", " + octal + ", " + hex);
        System.out.println("  India population (long): " + population);
        System.out.println("  float: " + price + ", double: " + scientific);
        System.out.println("  chars: " + letter + ", " + unicode + ", " + fromNumber + "  ('A' + 1 = " + (letter + 1) + ")");
        System.out.println("  boolean: " + (10 > 5));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P02_PrimitiveDataTypes
--------------------------------------------------------------------------------
Type     Bits   Minimum                Maximum               
byte     8      -128                   127                   
short    16     -32768                 32767                 
int      32     -2147483648            2147483647            
long     64     -9223372036854775808   9223372036854775807   
float    32     1.4E-45                3.4028235E38          
double   64     4.9E-324               1.7976931348623157E308
char     16     0                      65535                 
boolean  1*     false                  true                  
* boolean's size is not defined by the Java specification.

Default values of fields:
  byte=0 short=0 int=0 long=0 float=0.0 double=0.0 char=0 (\ u0000) boolean=false

Literal forms:
  255 as decimal/binary/octal/hex: 255, 255, 255, 255
  India population (long): 1428627663
  float: 99.99, double: 6.022E23
  chars: A, अ, B  ('A' + 1 = 66)
  boolean: true
*/
