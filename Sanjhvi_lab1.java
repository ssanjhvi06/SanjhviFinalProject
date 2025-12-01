/* 
COSC 111 LAB 1
@author SANJHVI 
@date September 3rd,2025
@version Fall 2025
This program collects inputs from the user regarding their total income 
three categories to budget for and the percentage of their total income to 
allocate for each category
The program then calculates the amount allocated for each category and determines if 
there is any of the total income left to go into savings then output the results

*/
import java.util.Scanner;

public class Sanjhvi_lab1 {
    public static void main (String[] args){
        
        //three string variables for each budgeting categories
        String rent;
        String groceries;
        String dining;
        //declaring variables for amounts 
        double rentPercent; 
        double groceriesPercent; 
        double diningPercent;

        //declaring variables for amount 
        double rentAmount; 
        double groceriesAmount;
        double diningAmount;
        double savingsAmount;

        //creating scanner for recieving an output 
        Scanner kb = new Scanner(System.in);
        

//get your monthly income 
//int variable for total income
double income; 
System.out.print("Enter your monthly income : ");
income = kb.nextDouble();

rent = "Rent";
//Category 1 budgeting--rent 
System.out.println("Enter the category you would like to budget for: " + rent);
System.out.print("Enter the percentage of the income you would like to budget for " + rent + ":");
rentPercent = kb.nextDouble();

groceries = "Groceries";// categroy name
//Category 2 budgeting--Groceries
System.out.println("Enter the category you would like to budget for: " + groceries);
System.out.print("Enter the percentage of the income you would like to budget for " + groceries + ":");
groceriesPercent = kb.nextDouble();



dining = "Dining";//category name
//Category 3 budgeting -- dining 
System.out.println("Enter the category you would like to budget for: " + dining);
System.out.print("Enter the percentage of the income you would like to budget for " + dining + ":");
diningPercent = kb.nextDouble();


//Calculations 
rentAmount = income * rentPercent;
groceriesAmount = income * groceriesPercent;
diningAmount = income * diningPercent;
savingsAmount = income - (rentAmount + groceriesAmount + diningAmount);


//printing results 
System.out.println("===========Monthly Budget=============");
System.out.println(rent + ": $" + rentAmount);
System.out.println(groceries + ": $" + groceriesAmount);
System.out.println(dining + ": $" + diningAmount);
System.out.println("Amount left for savings : $" + savingsAmount);

kb.close(); //closing the scanner 
    }

}

/*
SAMPLE OUTPUT:
Enter your monthly income : 1500
Enter the category you would like to budget for: Rent
Enter the percentage of the income you would like to budget for Rent:0.5
Enter the category you would like to budget for: Groceries
Enter the percentage of the income you would like to budget for Groceries:0.05
Enter the category you would like to budget for: Dining
Enter the percentage of the income you would like to budget for Dining:0.02
===========Monthly Budget=============
Rent: $750.0
Groceries: $75.0
Dining: $30.0
Amount left for savings : $645.0

 */
