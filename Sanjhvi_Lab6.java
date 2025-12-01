import java.util.Scanner;
public class Sanjhvi_Lab6 {
    
    static void printMenu (){

        System.out.println("Welcome to COSC ATM");
        System.out.println("1) Deposit");
        System.out.println("1) Withdraw");
        System.out.println("3) Check balance");
        System.out.println("4) Exit");

    }
/*FormatCents (int cents)
 * 
 */
    public static String formalCents(int cents) {
        String formatted = "";

        //calculate dollar amount of the cents formatted (i.e cents = 1205 -> 12.05)

        //build formatted string to include the dollar representation og the cents given 
        return formatted;
    }
/*
 * deposit (int balanceCents, int amountCents)
 * @param balanceCents = the amount in users acc prior to deposit
 * @param amountCents = the amount user wants to deposit
 */
public static int deposit (int balanceCents, int amountCents)
{
int updatedBalance = balanceCents;
//ensure that it is a postitive value 
//if so, add that amount to balanceCents
//else lets the user know the amount must be greater than zero
return updatedBalance;
}
/*withdraw (int balanceCents) allows the user to withdraw their account 
 * @param balanceCents = the amount in users acc prior to deposit
 * @param amountCents = the amount user wants to deposit
 */
static int withdraw (int balanceCents, int amountCents){

    int updateBalance = 0;
    //check amountcents is not greater than balance

    //if all good subtact amountCents from balanceCents
    return updateBalance;

}
/*readMenuChoice (Scanner kb)validates that it is between 1 and 4
 * @param kb Scanner used to read choice
 * @return validChoice
 */
static int readMenuChoice(Scanner kb){

    int validChoice = 0;
    System.out.print("Enter a menu choice");
    validChoice = kb.nextInt();
if (validChoice>=1 && validChoice <=4){
    return validChoice;
}
else{
    return readMenuChoice(kb);
}
    

}
/*
 * readAmountCents(Scanner kb, String prompt) vaidates amount entered by the user, must be positive)
 * converts amount to cents, reprompts if invalid]
 * @param kb Scanner used to read choice
 * @param prompt what user will be asked 
 * @return validCents
 */
static int readAmountCents(Scanner kb, String prompt)
{

    int validCents = 0;
    System.out.print(prompt);
    double dollars = kb.nextDouble();
    //check if dollar amt id greater than zero

    //convert into cents 
    validCents = (int)dollars * 100;

    return validCents;
}
static void printBalance(){

}


    public static void main(String[] args){
        Scanner kb = new Scanner(System.in);
        int choice = 0;
        int balanceCents = 0;

    do{
        printMenu();
        choice = readMenuChoice(kb);
        if (choice == 1){
            int amount = readAmountCents(kb, "Enter the amount in dollars ");
            deposit (balanceCents, amount);
        }
        else if (choice == 2){
            //withdraw method gets called
        } 
        else if (choice == 3){
            //printBalance method gets called 
        }
    } while (choice != 4);
        
        
        
        
kb.close();
    }
    
}
