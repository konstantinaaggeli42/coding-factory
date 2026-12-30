package gr.aueb.cf.ch11;

public class Main {

    public static void main(String[] args) {
        Student alice = new Student();  // default constructor
        Student bob = new Student();    // default constructor
        Student student = new Student(3, "John", "Lock");   // Overloaded constructor

        Teacher teacher = new Teacher();
        Student teacher2 = new Teacher(1, "Anna", "Smith");




        alice.setId(1);
        alice.setFirstname("Alice");
        alice.setLastname("Wonderland");

        System.out.println("id: " + alice.getID());
        System.out.println("firstname: " + alice.getFirstName());
        System.out.println("lastname: " + alice.getLastName());

    }
}
