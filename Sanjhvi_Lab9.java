import java.io.*;
import java.util.Scanner;
public class Sanjhvi_Lab9 {

    public static void main(String[] args){
        Scanner kb = new Scanner(System.in);
        int wordCount =0;
        int charCount =0;

        // TODO 1: Use a try/catch block to handle file reading.
        try {
            System.out.print("Enter the name of the file: ");
            String filename = kb.nextLine();

            File file = new File(filename);
            Scanner reader = new Scanner(file);

            while (reader.hasNext()){
                charCount++;
                String word = reader.next();
                //reader.next();
                wordCount++;
                charCount += word.length();


            }

            reader.close();
            System.out.println("Total words: " + wordCount);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            return;

        }
        
        // TODO 2: Add another try/catch block below to WRITE output to a new file.
        try {
            PrintWriter writer = new PrintWriter("output.txt");
            writer.println("Total words: " + wordCount);
            writer.close();

        } catch (FileNotFoundException e) {
            System.out.print("Error, Please try again.");
            kb.close();
        }
    }
}
