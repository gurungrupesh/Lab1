
public class Person {
    private String firstName;
    private String lastName;
    private String ID;
    private String title;
    private int YOB;


    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        this.YOB = YOB;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    public int getYOB() {
        return YOB;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYOB(int YOB) {
        this.YOB = YOB;
    }


    @Override
    public String toString() {
        return title + " " + firstName + " (" + ID + "), born " + YOB;
    }


    public String toCSV() {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return YOB == person.YOB &&
               firstName.equals(person.firstName) &&
               lastName.equals(person.lastName) &&
               ID.equals(person.ID) &&
               title.equals(person.title);
    }


    @Override
    public int hashCode() {
        return firstName.hashCode() + lastName.hashCode() + ID.hashCode() + 
               title.hashCode() + YOB;
    }
}