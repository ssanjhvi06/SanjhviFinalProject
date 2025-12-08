import java.util.ArrayList;

//This class represents a student 
//A student who has an ID, a name and their assignments
public class Student {
    

    private int studentId;
    private String name;
    private ArrayList<homework> homeworkList;

    //Constructors

    public Student(int studentId, String name){
        this.studentId = studentId;
        this.name = name;
        this.homeworkList = new ArrayList<homework>();
    }

    public int studentId(){
        return studentId;
    }

    public String getName(){
        return name;
    }

    //adding a homework object 
    public void addHomework(homework hw) {
        homeworkList.add(hw);

    }

    //now returning the list of homeworks 
    public ArrayList<homework> getHomeworkList(){
        return homeworkList;
    }

    //printing all the given commands 
    public void printHomeworks(){
        System.out.println("Homework for student: " + name + "ID: " + studentId);
        if (homeworkList.isEmpty()) {
            System.out.println("No homework.");
        } else {
            for (homework h : homeworkList){
                System.out.println("" + h.toString());
            }
        }
    }

}
