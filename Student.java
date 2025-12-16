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

//This class represents a student 
//A student who has an ID, a name and their assignments
public class Student {
    

    private int studentId;
    private String name;
    
    // homework array 
    private homework[] homeworkList;
    private int count;

    //Constructors

    public Student(int studentId, String name){
        this.studentId = studentId;
        this.name = name;
        homeworkList = new homework[10]; //I fixed the size of the array
        count =0;
    }

    public int studentId(){
        return studentId;
    }

    public String getName(){
        return name;
    }

    //adding homework to my array
    public void addHomework(homework hw){
        if (count < homeworkList.length) {
            homeworkList[count] = hw;
            count++;
        } else {
            System.out.println("Homework list is full, please try again.");
        }
    }


    //printing all the given commands 
    public void printHomeworks(){
        System.out.println("Homework for student: " + name + "ID: " + studentId);
        if (count == 0) {
            System.out.println("No homework.");
        } else {
            for (int i = 0; i < count; i++){
                System.out.println(" " + homeworkList[i].toString());
            }
        }
    }

    //for menu , getting homework by index
    //lets you get to a specific hw
    public homework getHomeworkAt(int index) {
        if (index >= 0 && index < count) {
            return homeworkList[index];
        }
        return null;
    }

    //get number of homeworks 
    public int getHomeworkCount() {
        return count;
    }

}
