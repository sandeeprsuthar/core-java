package unit03;

/**
 * P06 - The super keyword and the order of constructor calls.
 *   super(...)     - call the parent's constructor (must be the first statement)
 *   super.method() - call the parent's version of an overridden method
 *   super.field    - use the parent's field when the child has a field with the same name
 *
 * @author sandeeprsuthar
 */
public class P06_SuperKeyword {

    static class Person {
        String name;
        String role = "Person";
        Person(String name) {
            this.name = name;
            System.out.println("  1. Person constructor (" + name + ")");
        }
        String describe() { return name; }
    }

    static class Employee extends Person {
        double salary;
        String role = "Employee";                       // hides Person.role
        Employee(String name, double salary) {
            super(name);                                // parent part is built first
            this.salary = salary;
            System.out.println("  2. Employee constructor");
        }
        @Override String describe() { return super.describe() + ", salary " + salary; }
    }

    static class Manager extends Employee {
        int teamSize;
        Manager(String name, double salary, int teamSize) {
            super(name, salary);
            this.teamSize = teamSize;
            System.out.println("  3. Manager constructor");
        }
        @Override String describe() { return super.describe() + ", manages " + teamSize + " people"; }

        void roles() {
            System.out.println("  role = " + role + ", super.role = " + super.role + ", ((Person) this).role = " + ((Person) this).role);
        }
    }

    static class Base {
        Base() { System.out.println("  Base() called automatically - Java inserts super() if you do not"); }
    }
    static class Derived extends Base {
        Derived() { System.out.println("  Derived()"); }
    }

    public static void main(String[] args) {
        System.out.println("Creating a Manager - constructors run from the top of the hierarchy down:");
        Manager m = new Manager("Neha", 95000, 8);

        System.out.println("\nsuper.describe() builds on the parent's result:");
        System.out.println("  " + m.describe());

        System.out.println("\nsuper.field when names clash:");
        m.roles();

        System.out.println("\nImplicit super():");
        new Derived();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P06_SuperKeyword
--------------------------------------------------------------------------------
Creating a Manager - constructors run from the top of the hierarchy down:
  1. Person constructor (Neha)
  2. Employee constructor
  3. Manager constructor

super.describe() builds on the parent's result:
  Neha, salary 95000.0, manages 8 people

super.field when names clash:
  role = Employee, super.role = Employee, ((Person) this).role = Person

Implicit super():
  Base() called automatically - Java inserts super() if you do not
  Derived()
*/
