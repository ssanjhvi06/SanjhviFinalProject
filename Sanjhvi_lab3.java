/* 
COSC 111 LAB 3--Password Validator.
@author SANJHVI 
@date September 17th ,2025
@version Fall 2025
The objectives of this program include reading a password in string format;
Validate the length of the password;
By using a switch statement, also validate the end of the password;
Validate the case for each valid ending sequence adn then see if the output is valid or not and if it's not then why.

The password must satisfy the following conditions:
1. Length must be between 7 and 11 characters
2. Password must end in 'abc', 'xyz', '123'
3. If the password ends in 'abc', the password must contain an '@'
4. If the password ends in 'xyz', the third character has to be a digit
5. If the password ends in '123', the first and second character must be the square root of the third and fourth character.
*/

import java.util.Scanner;

public class Sanjhvi_lab3 {
public static void main (String[] args){

Scanner kb = new Scanner(System.in);
String pwd = "";
int length = 0;

    System.out.println("Welcome to Sanjhvi's Password Validator ");
    System.out.println("======================================= ");
    System.out.println("The password must satisfy the following conditions: ");
    System.out.println("1. The length must be atleast 7 and less than 11 characters long.");
    System.out.println("2. The password must end with either 'abc', 'xyz' or '123'.");
    System.out.println("3. If the password ends with 'abc', the password must contain an '@'.");
    System.out.println("4. If the password ends with 'xyz', the third character has to be a digit.");
    System.out.println("5. If the password ends with '123', the first and second character must be the square root of the third and fourth character.");
    System.out.println("======================================= ");

    System.out.println("Enter your desired password: ");
    pwd = kb.next();
    System.out.println("======================================= ");
    length = pwd.length();
    

    boolean validLength = false;
    boolean validEnding = false;
    boolean validCondition = false;

    String ending = "";
    //condition one:
    validLength = (length >=7 && length <11);
    //The ending (;ast three characters)
    if (length >= 3){
        ending = pwd.substring(length - 3, length);
    }
    

    //switch statements to check the endings 
    switch (ending){
        case "abc":
        validEnding = true;
        //the condition is it must contain "@"
        if (pwd.contains("@")){
            validCondition = true;
        }
        break;


        case "xyz":
        validEnding = true;
        //the condition the third character must be a digit
        if (Character.isDigit(pwd.charAt(2))){
            validCondition = true;
        }
        break;

        case "123":
        validEnding = true;
        if (length >=4) {
            int firstNum = Character.getNumericValue(pwd.charAt(0));
            int secondNum = Character.getNumericValue(pwd.charAt(1));
            int thirdNum = Character.getNumericValue(pwd.charAt(2));
            int fourthNum = Character.getNumericValue(pwd.charAt(3));

            int combined = Integer.parseInt("" + pwd.charAt(2) + pwd.charAt(3));

            if ((firstNum*firstNum == thirdNum) || (secondNum * secondNum == combined)) {
                validCondition = true;
            } else {
                validCondition = false; }
break;

        }
        default:
        validEnding = false;
        break;

        }
    System.out.println("========================");
    System.out.println("VALID LENGTH: " + validLength);
    System.out.println("VALID ENDING: " + validEnding);
    System.out.println("VALID CONDITION: " + validCondition);
    
    if (validLength && validEnding && validCondition){
        System.out.println (pwd + "is valid!");
    } else {
        System.out.println (pwd + " is invalid!");
    }


kb.close();
}
}
/*
 SAMPLE OUTPUT 
Welcome to Sanjhvi's Password Validator 
======================================= 
The password must satisfy the following conditions: 
1. The length must be atleast 7 and less than 11 characters long.
2. The password must end with either 'abc', 'xyz' or '123'.
3. If the password ends with 'abc', the password must contain an '@'.
4. If the password ends with 'xyz', the third character has to be a digit.
5. If the password ends with '123', the first and second character must be the square root of the third and fourth character.
======================================= 
Enter your desired password: 
0416kt123
======================================= 
========================
VALID LENGTH: true
VALID ENDING: true
VALID CONDITION: true
0416kt123is valid!
sanjhvi.@Sanjhvis-MacBook-Pro ~ % 

Welcome to Sanjhvi's Password Validator 
======================================= 
The password must satisfy the following conditions: 
1. The length must be atleast 7 and less than 11 characters long.
2. The password must end with either 'abc', 'xyz' or '123'.
3. If the password ends with 'abc', the password must contain an '@'.
4. If the password ends with 'xyz', the third character has to be a digit.
5. If the password ends with '123', the first and second character must be the square root of the third and fourth character.
======================================= 
Enter your desired password: 
kt23xyz
======================================= 
========================
VALID LENGTH: true
VALID ENDING: true
VALID CONDITION: true
kt23xyzis valid!
sanjhvi.@Sanjhvis-MacBook-Pro ~ % 

Welcome to Sanjhvi's Password Validator 
======================================= 
The password must satisfy the following conditions: 
1. The length must be atleast 7 and less than 11 characters long.
2. The password must end with either 'abc', 'xyz' or '123'.
3. If the password ends with 'abc', the password must contain an '@'.
4. If the password ends with 'xyz', the third character has to be a digit.
5. If the password ends with '123', the first and second character must be the square root of the third and fourth character.
======================================= 
Enter your desired password: 
2514kt123
======================================= 
========================
VALID LENGTH: true
VALID ENDING: true
VALID CONDITION: false
2514kt123 is invalid!
sanjhvi.@Sanjhvis-MacBook-Pro ~ % 


Welcome to Sanjhvi's Password Validator 
======================================= 
The password must satisfy the following conditions: 
1. The length must be atleast 7 and less than 11 characters long.
2. The password must end with either 'abc', 'xyz' or '123'.
3. If the password ends with 'abc', the password must contain an '@'.
4. If the password ends with 'xyz', the third character has to be a digit.
5. If the password ends with '123', the first and second character must be the square root of the third and fourth character.
======================================= 
Enter your desired password: 
$@kt456abc
======================================= 
========================
VALID LENGTH: true
VALID ENDING: true
VALID CONDITION: true
$@kt456abcis valid!
sanjhvi.@Sanjhvis-MacBook-Pro ~ % 
 */