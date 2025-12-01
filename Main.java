public class Main {

    //pseudocode:
    //1. Create a homework object
    //2. Print.
    //3. Mark as completed.
    //4. Print again.
    public static void main(String[] args){
        homework hw = new homework(1, "Project 1", "COSC 111", "10/11/25");


        System.out.println("homework:");
        System.out.println(hw.toString());

        hw.markComplete();

        System.out.println("\nAfter marking complete:");
        System.out.println(hw.toString());
    }
}
