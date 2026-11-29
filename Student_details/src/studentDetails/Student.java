package studentDetails;

// CREAET A MODEL CLASS TO SET DATA MODEL
public class Student {

    // CREATE VARIABLES FOR TABLE COLUMNS
    private int id;
    private String fname;
    private String lname;
    private int age;

    // CREATE CONSTRUCTOR TO CREATE CLASS OBJECTS
    public Student(int Id, String Fname, String Lname, int Age) {
        this.id = Id;
        this.fname = Fname;
        this.lname = Lname;
        this.age = Age;
    }

    // CREATE GETTER METHODS TO GET DATA FROM MODEL
    public int getId() {
        return id;
    }

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }

    public int getAge() {
        return age;
    }

    // CREATE SETTER METHODS TO SET DATA TO MODEL
    public void setLname(String lname) {
        this.lname = lname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
