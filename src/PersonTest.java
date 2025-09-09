
public class PersonTest {

    public void testConstructorAndToString() {
        Person p = new Person("Jane", "Doe", "123", "Dr", 1990);
        System.out.println("Expected: Dr Jane (123), born 1990");
        System.out.println("Actual: " + p.toString());
        System.out.println("Match: " + p.toString().equals("Dr Jane (123), born 1990"));
    }

    public void testSetters() {
        Person p = new Person("John", "Smith", "456", "Mr", 1980);
        p.setFirstName("Johnny");
        p.setTitle("Prof");
        System.out.println("Expected: Prof Johnny (456), born 1980");
        System.out.println("Actual: " + p.toString());
        System.out.println("Match: " + p.toString().equals("Prof Johnny (456), born 1980"));
    }

    public void testToCSV() {
        Person p = new Person("Alice", "Brown", "789", "Ms", 2000);
        System.out.println("Expected: Alice,Brown,789,Ms,2000");
        System.out.println("Actual: " + p.toCSV());
        System.out.println("Match: " + p.toCSV().equals("Alice,Brown,789,Ms,2000"));
    }

    public void testEquals() {
        Person p1 = new Person("Tom", "Wulf", "001", "Prof", 1965);
        Person p2 = new Person("Tom", "Wulf", "001", "Prof", 1965);
        System.out.println("Equals test: " + p1.equals(p2));
    }

    public static void main(String[] args) {
        PersonTest test = new PersonTest();
        test.testConstructorAndToString();
        test.testSetters();
        test.testToCSV();
        test.testEquals();
    }
}
