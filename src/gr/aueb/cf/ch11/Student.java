package gr.aueb.cf.ch11;

/**
 * POJO (Plain Old Java Object) class that represents a Student
 * Java Bean ara data classes that represent a Student.
 * Data class με τουλάχιστον ένα default constructor, getters and setters
 * με σύμβαση.
 */
public class Student {
    private int id;
    private String firstname;
    private String lastname;

//    // Default constructor - Parameterless constructor
//    public Student() {
//        id = 0;
//        firstname = null;
//        lastname = null;
//    }

    public Student() {

    }

    // Overloaded constructor
    public Student(int id, String firstname, String lastname) {
        this.id  = id;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
}
