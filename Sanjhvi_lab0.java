/* 
COSC 111 LAB 0
Submission-- September 3rd, 2025
@author SANJHVI 
@version Fall 2025
This program will calculate how much change someone has in their
pocket. It will prompt the user for input perform some calcuations 
and output the rest.
*/


import java.util.Scanner;
public class Sanjhvi_lab0 {
    public static void main(String[] args){
        //variable declaration 
        int quarters = 0;
        int dimes = 0;
        int nickels = 0;
        int pennies = 0;
        Scanner kb = new Scanner(System.in);
    //prompt the user for quarters
System.out.print("Enter quarters: ");
quarters = kb.nextInt();
    //prompt the user for dimes 
System.out.print("Enter dimes: ");
dimes = kb.nextInt();
    //prompt the user for nickels
System.out.print("Enter nickels: ");
nickels = kb.nextInt();
    //calculate the value in pennies 
System.out.print("Enter pennies: ");
pennies = kb.nextInt();
//calculate the total value iin cents
int total = 0;
total = (quarters * 25) + (dimes * 10 ) +(nickels * 5)+ (pennies);
//Print the result 
System.out.print("Total value of change: " + total + "cents");
    
    }
}