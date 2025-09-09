import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class PersonGenerator {


    public static void writeToCSV(String filename, ArrayList<Person> people) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Person p : people) {
                writer.write(p.toCSV() + "\n");
            }
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Person("Rupesh", "Gurung", "001", "Mr", 2000));
        people.add(new Person("Alina", "Rai", "002", "Ms", 2001));
        writeToCSV("people.csv", people);
    }
}
