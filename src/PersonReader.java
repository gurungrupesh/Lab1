import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class PersonReader {


    public static ArrayList<Person> readFromCSV(String filename) {
        ArrayList<Person> people = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String[] tokens = scanner.nextLine().split(",");
                if (tokens.length == 5) {
                    String firstName = tokens[0];
                    String lastName = tokens[1];
                    String ID = tokens[2];
                    String title = tokens[3];
                    int YOB = Integer.parseInt(tokens[4]);
                    people.add(new Person(firstName, lastName, ID, title, YOB));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return people;
    }
}
