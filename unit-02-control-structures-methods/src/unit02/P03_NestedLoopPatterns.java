package unit02;

/**
 * P03 - Lab experiment 1 (part 1): programs using NESTED for loops.
 * The outer loop chooses the row, the inner loop prints the columns of that row.
 *
 * @author sandeeprsuthar
 */
public class P03_NestedLoopPatterns {

    public static void main(String[] args) {
        int n = 5;

        System.out.println("1) Right triangle");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) System.out.print("* ");
            System.out.println();
        }

        System.out.println("\n2) Pyramid");
        for (int row = 1; row <= n; row++) {
            for (int s = 1; s <= n - row; s++) System.out.print(" ");
            for (int c = 1; c <= 2 * row - 1; c++) System.out.print("*");
            System.out.println();
        }

        System.out.println("\n3) Diamond");
        for (int row = -n + 1; row <= n - 1; row++) {
            int stars = n - Math.abs(row);
            for (int s = 0; s < n - stars; s++) System.out.print(" ");
            for (int c = 0; c < 2 * stars - 1; c++) System.out.print("*");
            System.out.println();
        }

        System.out.println("\n4) Floyd's triangle");
        int num = 1;
        for (int row = 1; row <= n; row++) {
            for (int c = 1; c <= row; c++) System.out.printf("%3d", num++);
            System.out.println();
        }

        System.out.println("\n5) Pascal's triangle");
        for (int row = 0; row < 6; row++) {
            for (int s = 0; s < 6 - row; s++) System.out.print("  ");
            int value = 1;
            for (int c = 0; c <= row; c++) {
                System.out.printf("%4d", value);
                value = value * (row - c) / (c + 1);
            }
            System.out.println();
        }

        System.out.println("\n6) Number pyramid (palindrome rows)");
        for (int row = 1; row <= n; row++) {
            for (int s = 0; s < n - row; s++) System.out.print(" ");
            for (int c = 1; c <= row; c++) System.out.print(c);
            for (int c = row - 1; c >= 1; c--) System.out.print(c);
            System.out.println();
        }

        System.out.println("\n7) Hollow square");
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= n; c++) System.out.print(r == 1 || r == n || c == 1 || c == n ? "# " : "  ");
            System.out.println();
        }

        System.out.println("\n8) Real world: multiplication chart 1-6");
        System.out.print("   |");
        for (int c = 1; c <= 6; c++) System.out.printf("%4d", c);
        System.out.println("\n---+------------------------");
        for (int r = 1; r <= 6; r++) {
            System.out.printf("%2d |", r);
            for (int c = 1; c <= 6; c++) System.out.printf("%4d", r * c);
            System.out.println();
        }

        System.out.println("\n9) Real world: cinema seat map (X = booked)");
        String booked = "B3 B4 C5 E1 E2";
        System.out.println("     1 2 3 4 5 6");
        for (char row = 'A'; row <= 'E'; row++) {
            System.out.print("  " + row + "  ");
            for (int seat = 1; seat <= 6; seat++) System.out.print(booked.contains("" + row + seat) ? "X " : ". ");
            System.out.println();
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P03_NestedLoopPatterns
--------------------------------------------------------------------------------
1) Right triangle
* 
* * 
* * * 
* * * * 
* * * * * 

2) Pyramid
    *
   ***
  *****
 *******
*********

3) Diamond
    *
   ***
  *****
 *******
*********
 *******
  *****
   ***
    *

4) Floyd's triangle
  1
  2  3
  4  5  6
  7  8  9 10
 11 12 13 14 15

5) Pascal's triangle
               1
             1   1
           1   2   1
         1   3   3   1
       1   4   6   4   1
     1   5  10  10   5   1

6) Number pyramid (palindrome rows)
    1
   121
  12321
 1234321
123454321

7) Hollow square
# # # # # 
#       # 
#       # 
#       # 
# # # # # 

8) Real world: multiplication chart 1-6
   |   1   2   3   4   5   6
---+------------------------
 1 |   1   2   3   4   5   6
 2 |   2   4   6   8  10  12
 3 |   3   6   9  12  15  18
 4 |   4   8  12  16  20  24
 5 |   5  10  15  20  25  30
 6 |   6  12  18  24  30  36

9) Real world: cinema seat map (X = booked)
     1 2 3 4 5 6
  A  . . . . . . 
  B  . . X X . . 
  C  . . . . X . 
  D  . . . . . . 
  E  X X . . . .
*/
