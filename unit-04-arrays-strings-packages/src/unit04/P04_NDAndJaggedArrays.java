package unit04;

import java.util.Arrays;

/**
 * P04 - N-dimensional arrays and jagged arrays.
 *   3-D array  : int[block][floor][room]
 *   Jagged     : rows of DIFFERENT lengths (each row is its own array)
 *
 * @author sandeeprsuthar
 */
public class P04_NDAndJaggedArrays {

    public static void main(String[] args) {
        System.out.println("1) 3-D array: hostel occupancy [block][floor][room] (1 = occupied)");
        int[][][] hostel = new int[2][3][4];
        hostel[0][0][1] = 1; hostel[0][2][3] = 1; hostel[1][1][0] = 1; hostel[1][1][1] = 1; hostel[1][2][2] = 1;
        int occupied = 0;
        for (int b = 0; b < hostel.length; b++) {
            System.out.println("   Block " + (char) ('A' + b));
            for (int f = 0; f < hostel[b].length; f++) {
                System.out.print("     Floor " + f + ": ");
                for (int r = 0; r < hostel[b][f].length; r++) {
                    System.out.print(hostel[b][f][r] == 1 ? "[X]" : "[ ]");
                    occupied += hostel[b][f][r];
                }
                System.out.println();
            }
        }
        int totalRooms = hostel.length * hostel[0].length * hostel[0][0].length;
        System.out.println("   Occupied " + occupied + " of " + totalRooms + " rooms");

        System.out.println("\n2) Jagged array: Pascal's triangle stored row by row");
        int[][] pascal = new int[6][];
        for (int i = 0; i < pascal.length; i++) {
            pascal[i] = new int[i + 1];                   // row i has i+1 elements
            pascal[i][0] = pascal[i][i] = 1;
            for (int j = 1; j < i; j++) pascal[i][j] = pascal[i - 1][j - 1] + pascal[i - 1][j];
        }
        for (int[] row : pascal) System.out.println("   length " + row.length + ": " + Arrays.toString(row));

        System.out.println("\n3) Jagged array: marks of students who took different numbers of electives");
        String[] names = {"Asha", "Bhavin", "Charmi"};
        int[][] electiveMarks = {{88, 92}, {75}, {69, 81, 90, 77}};
        for (int i = 0; i < names.length; i++) {
            int sum = 0;
            for (int m : electiveMarks[i]) sum += m;
            System.out.printf("   %-7s %-18s avg %.1f%n", names[i], Arrays.toString(electiveMarks[i]), (double) sum / electiveMarks[i].length);
        }

        System.out.println("\n4) Printing nested arrays: Arrays.deepToString");
        System.out.println("   " + Arrays.deepToString(electiveMarks));
        char[][] ticTacToe = {{'X', 'O', 'X'}, {' ', 'X', 'O'}, {'O', ' ', 'X'}};
        System.out.println("   Tic-tac-toe board, diagonal winner: " + (ticTacToe[0][0] == ticTacToe[1][1] && ticTacToe[1][1] == ticTacToe[2][2] ? ticTacToe[0][0] : '-'));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P04_NDAndJaggedArrays
--------------------------------------------------------------------------------
1) 3-D array: hostel occupancy [block][floor][room] (1 = occupied)
   Block A
     Floor 0: [ ][X][ ][ ]
     Floor 1: [ ][ ][ ][ ]
     Floor 2: [ ][ ][ ][X]
   Block B
     Floor 0: [ ][ ][ ][ ]
     Floor 1: [X][X][ ][ ]
     Floor 2: [ ][ ][X][ ]
   Occupied 5 of 24 rooms

2) Jagged array: Pascal's triangle stored row by row
   length 1: [1]
   length 2: [1, 1]
   length 3: [1, 2, 1]
   length 4: [1, 3, 3, 1]
   length 5: [1, 4, 6, 4, 1]
   length 6: [1, 5, 10, 10, 5, 1]

3) Jagged array: marks of students who took different numbers of electives
   Asha    [88, 92]           avg 90.0
   Bhavin  [75]               avg 75.0
   Charmi  [69, 81, 90, 77]   avg 79.3

4) Printing nested arrays: Arrays.deepToString
   [[88, 92], [75], [69, 81, 90, 77]]
   Tic-tac-toe board, diagonal winner: X
*/
