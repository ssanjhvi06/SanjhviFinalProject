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

public class homework {
    //declaring attributes 
    private int id;
    private String title;
    private String course;
    private String dueDate;
    private boolean completed;




    //constructors to initialise the values 
    public homework(int id, String title, String course, String dueDate){
        this.id = id;
        this.title = title;
        this.course = course;
        this.dueDate = dueDate;
        this.completed = false;

    }

    //getters

    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getCourse(){
        return course;
    }
    public String getDueDate(){
        return dueDate;
    }
    public boolean isCompleted(){
        return completed;
    }

    //setters
    public void setTitle(String title){
        this.title = title;
    }
    public void setCourse(String course){
        this.course = course;
    }
    public void setDueDate(String DueDate){
        this.dueDate = DueDate;
    }

    //remaining methods
    public void markComplete(){
        completed = true;
    }
    public void recheck(){
        completed = false;
    }

    //toString to declare properly
    @Override
    public String toString(){
        return "Homework ID: " + id +
        "Title: " + title +
        "Course: " + course +
        "Due date: " + dueDate +
        "Completed: " + completed;
    }
}
