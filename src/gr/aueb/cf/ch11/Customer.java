package gr.aueb.cf.ch11;

/**
 * Customer POJO - java Bean Class
 */
public class Customer {

    private long id;
    private String firstname;
    private String lastname;
    private String taxnumber;
    private String phoneNumber;
    private String Regeion;
    private String prefecture;
    private String city;
    private String street;
    private String streetNumber;
    private String zipCode;


    public Customer(long id, String firstname, String lastname, String taxnumber, String phoneNumber, String regeion, String prefecture, String city, String street, String streetNumber, String zipCode) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.taxnumber = taxnumber;
        this.phoneNumber = phoneNumber;
        Regeion = regeion;
        this.prefecture = prefecture;
        this.city = city;
        this.street = street;
        this.streetNumber = streetNumber;
        this.zipCode = zipCode;
    }
}
