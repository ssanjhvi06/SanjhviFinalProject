public class homework {
    //declaring attributes 
    private int id;
    private String title;
    private String course;
    private String dueDate;
    private boolean completed;




    //constructors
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

    //remaining methds
    public void markComplete(){
        completed = true;
    }
    public void recheck(){
        completed = false;
    }

    //toString to declare properly
    public String toString(){
        return "Homework ID: " + id +
        "Title: " + title +
        "Course: " + course +
        "Due date: " + dueDate +
        "Completed: " + completed;
    }
}
