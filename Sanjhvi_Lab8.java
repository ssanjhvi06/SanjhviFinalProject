import java.util.Scanner;

public class Sanjhvi_Lab8 {
    public static void main(String args[]) {
        Scanner kb = new Scanner(System.in);
        String[][] seats = {
                { "Alice", "Ben", "Carlos" },
                { "David", "Ella", "Frank" },
                { "Grace", "Henry", "Ivy" }
        };
        System.out.println("Original seating chart: ");
        printSeat(seats);
        System.out.print("\nEnter a row to be updated:");
        int row = kb.nextInt();
        System.out.print("\nEnter a column to be updated:");
        int col = kb.nextInt();

        if (row >= 0 && row < seats.length && col >= 0 && col < seats.length) {
            System.out.print("\nEnter a name: ");
            String name = kb.next();
            seats[row][col] = name;
            System.out.println("\nUpdated seating chart");
            printSeat(seats);
        } else {
            System.out.print("\nInvalid row/column entered");
        }
kb.close();
    }

    public static void printSeat(String[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats.length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
        
    }

}
