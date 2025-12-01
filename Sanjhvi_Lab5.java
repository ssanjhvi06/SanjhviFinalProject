/*
 * COSC 111 LAB 5--Fvaourite numbers tracker.
@author SANJHVI 
@date October 1 ,2025
@version Fall 2025
 * A small program that asks user for their favorite number and stores them in an array
 * Then reports some sample results.
 * 
 */
import java.util.Scanner;

public class Sanjhvi_Lab5 {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);


        //Input

        //Part 1:
        System.out.println("How many favourite numbers do you have?: ");
        int size = kb.nextInt();

        if (size > 0){
        int[] nums = new int[size]; // creating and initialising int array of users specified size


        //populating the array with user's output
        for (int i = 0; i < size; i++){
            System.out.println("Enter number # " + (i+1) + " : ");
            nums[i] = kb.nextInt();

        }



        //Part 2:
        System.out.print("\nYou entered: " );
        for ( int i = 0; i < size; i++) {
        System.out.print(nums[i] + " ");

        }
        

        System.out.print("\nIn reverse: ");
        for (int i = size - 1 ; i >= 0 ; i--){
            System.out.print(nums[i] + " ");
        }


        int sum = 0;
        double avg = 0;
        int largest = nums[0];
        int smallest = nums[0];

        
        for ( int i = 0; i < size; i++){
            //increment sum
            sum += nums[i]; // sum = sum + nums[i]
            //update largest

            if (nums[i] > largest) {
                largest = nums[i];
            }
            //update smallest 
            else if (nums[i] < smallest)
                smallest = nums[i];
        }
        avg = (double) sum / size;


        
        System.out.println("\nSum = " + sum );
        System.out.println("\nAverage = " + avg );
        System.out.println("\nLargest = " + largest);
        System.out.println("\nSmallest = " + smallest );

        } else {
            System.out.print("The array was empty. Please enter a number."); 
        }
    }
}

