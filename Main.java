/*
author @SANJHVI
COSC 111 FINAL PROJECT
Where and how I used AI: 
I used AI for debugging purposes and when i was stuck with my code for a whole day not knowing 
why it was not working, i copied my homework class and pasted it in there and asked it what the
issue was. That helped me get through my code. I also used it for menu structure ideas for my main 
class as i did not know what to do for the menu options. But all of the reviewing and undertanding of 
the code was done by me and i understood and wrote the codes and came up with the idea of homework
tracker app myself.
 */


import java.util.Scanner;
public class Main {

    //pseudocode:
    //1. Create a homework object
    //2. Display the menu options for the user to choose 
    //3. User adds or marks homework done as completed 
    //4. Print/ exit.
    public static void main(String[] args){
        Scanner kb = new Scanner(System.in);

         //1. create a student

        Student student = new Student( 1, "Mira");
        int choice = 0;

        while (choice != 4) {
            System.out.println("Homework Tracker Menu");
            System.out.println("1. Add new homework");
            System.out.println("2. View your homework");
            System.out.println("3. Mark homework complete");
            System.out.println("4. Exit");
            System.out.println("Please Enter Your Choice: ");

            choice = kb.nextInt();
            kb.nextLine();


            //now putting in the choices if user decides to chose from the menu options
            switch (choice) {

                case 1:
                    System.out.println("Title: ");
                    String title = kb.nextLine();

                    System.out.println("Due Date: ");
                    String dueDate = kb.nextLine();

                    System.out.println("Course name: ");
                    String course = kb.nextLine();

                    int id = student.getHomeworkCount() + 1;
                    homework hw = new homework( id, title, course, dueDate);
                    student.addHomework(hw);

                    System.out.println("Homework has been added. ");
                    break;
                case 2:
                    student.printHomeworks();
                    break;
                case 3:
                    if (student.getHomeworkCount() == 0) {
                        System.out.println("No homework to mark complete. ");
                        break;
                    }  
                    student.printHomeworks();
                    System.out.print("Enter homework to mark complete:");
                    int index = kb.nextInt() - 1;
                    
                    homework w = student.getHomeworkAt(index);
                    if (w != null) {
                        w.markComplete();
                        System.out.println("Homework marked complete.");
                    } else {
                        System.out.println("Invalid selection.");
                    }
                    break;
                case 4:
                    System.out.println("Exiting the program");
                    break;
                
                default:
                    System.out.println("Invalid choice.");


            }
        }
        kb.close();
        
    }
}
