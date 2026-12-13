package unit05;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

/**
 * P02 - Classification of exceptions and the Throwable hierarchy.
 *
 *   Throwable
 *    +-- Error            serious JVM problems (OutOfMemoryError, StackOverflowError) - do not catch
 *    +-- Exception
 *         +-- checked exceptions   (IOException, SQLException...) - compiler FORCES you to handle/declare
 *         +-- RuntimeException     unchecked - programming bugs (NullPointer, ArrayIndex...)
 *
 * This program prints the real class chain of common exceptions using getSuperclass().
 *
 * @author sandeeprsuthar
 */
public class P02_ExceptionHierarchy {

    public static void main(String[] args) {
        Class<?>[] types = {
            ArithmeticException.class, NullPointerException.class, ArrayIndexOutOfBoundsException.class,
            NumberFormatException.class, ClassCastException.class, IllegalStateException.class,
            FileNotFoundException.class, IOException.class, SQLException.class, InterruptedException.class,
            StackOverflowError.class, OutOfMemoryError.class
        };
        System.out.printf("%-32s %-10s %s%n", "Exception", "Kind", "Chain up to Throwable");
        for (Class<?> t : types) {
            StringBuilder chain = new StringBuilder();
            for (Class<?> c = t.getSuperclass(); c != null && c != Object.class; c = c.getSuperclass()) chain.append(" -> ").append(c.getSimpleName());
            System.out.printf("%-32s %-10s %s%n", t.getSimpleName(), kind(t), chain.substring(4));
        }

        System.out.println("\nA real Error: infinite recursion");
        try {
            recurse(1);
        } catch (StackOverflowError e) {
            System.out.println("  caught " + e.getClass().getSimpleName() + " (only for demonstration - Errors are normally not caught)");
        }

        System.out.println("\nThrowable methods:");
        Exception e = new IllegalArgumentException("age must be positive", new NumberFormatException("For input string: \"-x\""));
        System.out.println("  getMessage()        = " + e.getMessage());
        System.out.println("  toString()          = " + e);
        System.out.println("  getCause()          = " + e.getCause());
        System.out.println("  getStackTrace()[0]  = " + e.getStackTrace()[0].getMethodName() + " in " + e.getStackTrace()[0].getFileName());
    }

    static String kind(Class<?> t) {
        if (Error.class.isAssignableFrom(t)) return "Error";
        if (RuntimeException.class.isAssignableFrom(t)) return "unchecked";
        return "checked";
    }

    static int recurse(int n) { return recurse(n + 1) + 1; }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P02_ExceptionHierarchy
--------------------------------------------------------------------------------
Exception                        Kind       Chain up to Throwable
ArithmeticException              unchecked  RuntimeException -> Exception -> Throwable
NullPointerException             unchecked  RuntimeException -> Exception -> Throwable
ArrayIndexOutOfBoundsException   unchecked  IndexOutOfBoundsException -> RuntimeException -> Exception -> Throwable
NumberFormatException            unchecked  IllegalArgumentException -> RuntimeException -> Exception -> Throwable
ClassCastException               unchecked  RuntimeException -> Exception -> Throwable
IllegalStateException            unchecked  RuntimeException -> Exception -> Throwable
FileNotFoundException            checked    IOException -> Exception -> Throwable
IOException                      checked    Exception -> Throwable
SQLException                     checked    Exception -> Throwable
InterruptedException             checked    Exception -> Throwable
StackOverflowError               Error      VirtualMachineError -> Error -> Throwable
OutOfMemoryError                 Error      VirtualMachineError -> Error -> Throwable

A real Error: infinite recursion
  caught StackOverflowError (only for demonstration - Errors are normally not caught)

Throwable methods:
  getMessage()        = age must be positive
  toString()          = java.lang.IllegalArgumentException: age must be positive
  getCause()          = java.lang.NumberFormatException: For input string: "-x"
  getStackTrace()[0]  = main in P02_ExceptionHierarchy.java
*/
