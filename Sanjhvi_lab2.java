/* 
COSC 111 LAB 2
@author SANJHVI 
@date September 10th ,2025
@version Fall 2025
This program estimates tuition costs based off of three factors:
Residency, Enrollment status, Living situation;
*/

import java.util.Scanner;

public class Sanjhvi_lab2 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);
        int baseRate = 0;
        int housingFee = 0;
        int credits = 0;

        System.out.println("=============================");
        System.out.println("Welcome to Tuition Calculator");
        System.out.println("=============================");

        // read residency status
        System.out.println("Enter you residency: ");
        System.out.println("1. Resident");
        System.out.println("2. Non-Resident");
        System.out.println("Your choice: ");
        int residency = kb.nextInt();

        switch (residency) {
            case 1:// resident
                baseRate = 300;
                break;

            case 2: // non resident
                baseRate = 550;
                break;

            default:
                System.out.print("Invalid input");
                return;

        }
        // read enrollment status
        System.out.println("Enter your enrollment status: ");
        System.out.println("1. Full-time");
        System.out.println("1. Part-time");
        System.out.println("Your choice: ");
        int enrollment = kb.nextInt();
        switch (enrollment) {
            case 1:// full time
                credits = 12;
                break;

            case 2: // non resident
                credits = 6;
                break;

            default:
                System.out.print("Invalid input");
                return;

        }
        // Living situation
        System.out.println("Enter your living situation: ");
        System.out.println("1. Commuter");
        System.out.println("1. Living on campus");
        System.out.println("Your choice: ");
        int living = kb.nextInt();

        switch (living) {
            case 1:// fCommuter
                housingFee = 0;
                break;

            case 2: // Lives on campus
                housingFee = 4000;
                break;

            default:
                System.out.print("Invalid input");
                return;

        }

        // calculate tuition
        int baseTuition = baseRate * credits;
        int totalTuition = baseTuition + housingFee;

        // displaying the output results
        System.out.println("==========================");
        System.out.println("Residency: " + (residency == 1 ? "Resident" : "Non-Resident"));
        System.out.println("Enrollment: " + (enrollment == 1 ? "Full-Time" : "Part-Time"));
        System.out.println("Living: " + (living == 1 ? "Commuter" : "On Campus"));
        System.out.println("Base Tuition: $" + baseTuition);
        System.out.println("Housing Fee: $" + housingFee);
        System.out.println("-------------------------");
        System.out.println("Total Tuition: $" + totalTuition);
        System.out.println("==========================");

    }
}
/*
 * =============================
 * Welcome to Tuition Calculator
 * =============================
 * Enter you residency:
 * 1. Resident
 * 2. Non-Resident
 * Your choice:
 * 2
 * Enter your enrollment status:
 * 1. Full-time
 * 1. Part-time
 * Your choice:
 * 1
 * Enter your living situation:
 * 1. Commuter
 * 1. Living on campus
 * Your choice:
 * 2
 * ==========================
 * Residency: Non-Resident
 * Enrollment: Full-Time
 * Living: On Campus
 * Base Tuition: $6600
 * Housing Fee: $4000
 * -------------------------
 * Total Tuition: $10600
 * ==========================
 * sanjhvi.@Sanjhvis-MacBook-Pro ~ %
 */