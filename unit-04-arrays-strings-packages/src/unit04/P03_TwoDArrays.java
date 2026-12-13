package unit04;

/**
 * P03 - Two-dimensional arrays (matrices): an array of arrays, accessed with [row][column].
 * Matrix addition, multiplication, transpose, row/column totals and a symmetric check.
 *
 * @author sandeeprsuthar
 */
public class P03_TwoDArrays {

    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7, 8}, {9, 10}, {11, 12}};
        int[][] c = {{6, 5, 4}, {3, 2, 1}};

        print("A (2x3)", a);
        print("B (3x2)", b);
        print("A + C", add(a, c));
        print("A x B (2x2)", multiply(a, b));
        print("Transpose of A (3x2)", transpose(a));

        int[][] sym = {{1, 7, 3}, {7, 4, 5}, {3, 5, 6}};
        System.out.println("Is {{1,7,3},{7,4,5},{3,5,6}} symmetric? " + isSymmetric(sym));

        System.out.println("\nReal world: weekly sales of 3 shops (rows) over 4 weeks (columns)");
        String[] shops = {"Nadiad", "Anand", "Vadodara"};
        int[][] sales = {{120, 135, 150, 110}, {90, 95, 80, 105}, {200, 180, 220, 210}};
        System.out.printf("%-10s %5s %5s %5s %5s %7s%n", "Shop", "W1", "W2", "W3", "W4", "Total");
        int[] weekTotals = new int[4];
        for (int r = 0; r < sales.length; r++) {
            int rowTotal = 0;
            System.out.printf("%-10s", shops[r]);
            for (int w = 0; w < sales[r].length; w++) {
                System.out.printf(" %5d", sales[r][w]);
                rowTotal += sales[r][w];
                weekTotals[w] += sales[r][w];
            }
            System.out.printf(" %7d%n", rowTotal);
        }
        System.out.printf("%-10s", "Total");
        for (int t : weekTotals) System.out.printf(" %5d", t);
        System.out.println();
    }

    static int[][] add(int[][] x, int[][] y) {
        int[][] r = new int[x.length][x[0].length];
        for (int i = 0; i < x.length; i++)
            for (int j = 0; j < x[0].length; j++) r[i][j] = x[i][j] + y[i][j];
        return r;
    }

    static int[][] multiply(int[][] x, int[][] y) {
        if (x[0].length != y.length) throw new IllegalArgumentException("columns of A must equal rows of B");
        int[][] r = new int[x.length][y[0].length];
        for (int i = 0; i < x.length; i++)
            for (int j = 0; j < y[0].length; j++)
                for (int k = 0; k < y.length; k++) r[i][j] += x[i][k] * y[k][j];
        return r;
    }

    static int[][] transpose(int[][] x) {
        int[][] t = new int[x[0].length][x.length];
        for (int i = 0; i < x.length; i++)
            for (int j = 0; j < x[0].length; j++) t[j][i] = x[i][j];
        return t;
    }

    static boolean isSymmetric(int[][] m) {
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < i; j++) if (m[i][j] != m[j][i]) return false;
        return true;
    }

    static void print(String title, int[][] m) {
        System.out.println(title + ":");
        for (int[] row : m) {
            for (int v : row) System.out.printf("%5d", v);
            System.out.println();
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P03_TwoDArrays
--------------------------------------------------------------------------------
A (2x3):
    1    2    3
    4    5    6
B (3x2):
    7    8
    9   10
   11   12
A + C:
    7    7    7
    7    7    7
A x B (2x2):
   58   64
  139  154
Transpose of A (3x2):
    1    4
    2    5
    3    6
Is {{1,7,3},{7,4,5},{3,5,6}} symmetric? true

Real world: weekly sales of 3 shops (rows) over 4 weeks (columns)
Shop          W1    W2    W3    W4   Total
Nadiad       120   135   150   110     515
Anand         90    95    80   105     370
Vadodara     200   180   220   210     810
Total        410   410   450   425
*/
